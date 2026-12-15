package com.example.controller;

import com.example.entity.Role;
import com.example.entity.User;
import com.example.service.RoleService;
import com.example.service.UserService;
import com.example.service.impl.RoleServiceImpl;
import com.example.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * 登录控制器。
 * GET  /login -> 展示登录页
 * POST /login -> 校验用户名密码，成功后再查角色，按角色跳到各自首页
 *
 * 注意：本示例密码为明文（教学用），生产环境必须改为加密存储 + 加盐校验。
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserServiceImpl();
    private final RoleService roleService = new RoleServiceImpl();

    /** 展示登录页 */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    /** 处理登录提交 */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 1. 账号密码校验（沿用原有逻辑，未做任何推翻）
        User user = userService.login(username, password);
        if (user == null) {
            req.setAttribute("error", "用户名或密码错误");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        // 2. 通过 t_user_role 关联表取出该用户的全部角色，挑一个主角色
        List<Role> roles = roleService.findByUserId(user.getId());
        Role primaryRole = pickPrimaryRole(roles);
        if (primaryRole == null) {
            // 没分配角色无法进入任何业务模块，直接拒绝登录
            req.setAttribute("error", "该账号未分配角色，请联系管理员");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        // 3. 登录成功：用户 + 角色一起放进 Session
        HttpSession session = req.getSession();
        session.setAttribute("loginUser", user);
        session.setAttribute("loginRole", primaryRole.getRoleCode());
        session.setAttribute("loginRoleName", primaryRole.getRoleName());

        // 4. 按角色跳转到不同首页
        resp.sendRedirect(req.getContextPath() + homePath(primaryRole.getRoleCode()));
    }

    /**
     * 从用户的多个角色中挑一个"主角色"，优先级：ADMIN > TEACHER > STUDENT。
     * 一个用户理论上可以有多个角色，MVP 只用一个决定跳转与菜单。
     *
     * @return 主角色；列表为空时返回 null
     */
    private Role pickPrimaryRole(List<Role> roles) {
        if (roles == null || roles.isEmpty()) {
            return null;
        }
        Role admin = null;
        Role teacher = null;
        for (Role role : roles) {
            String code = role.getRoleCode();
            if ("ADMIN".equals(code)) {
                admin = role;
            } else if ("TEACHER".equals(code)) {
                teacher = role;
            }
        }
        if (admin != null) {
            return admin;
        }
        if (teacher != null) {
            return teacher;
        }
        return roles.get(0);
    }

    /**
     * 角色编码 -> 首页路径。
     *
     * @param roleCode ADMIN / TEACHER / STUDENT
     * @return 该角色的首页路径，未知角色兜底到登录页
     */
    private String homePath(String roleCode) {
        if ("ADMIN".equals(roleCode)) {
            return "/admin/home";
        }
        if ("TEACHER".equals(roleCode)) {
            return "/teacher/home";
        }
        if ("STUDENT".equals(roleCode)) {
            return "/student/home";
        }
        return "/login";
    }
}

package com.example.controller;

import com.example.entity.User;
import com.example.service.UserService;
import com.example.service.impl.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 用户模块控制器，统一处理 /user/* 请求。
 * 通过 getPathInfo() 区分具体操作：
 *   GET  /user/list   -> 列表
 *   GET  /user/add    -> 新增页
 *   POST /user/add    -> 执行新增
 *   GET  /user/edit   -> 修改页
 *   POST /user/edit   -> 执行修改
 *   GET  /user/delete -> 删除
 */
@WebServlet("/user/*")
public class UserServlet extends HttpServlet {

    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            path = "/list";
        }
        if ("/add".equals(path)) {
            // 只负责跳转到新增页
            req.getRequestDispatcher("/WEB-INF/views/user-add.jsp").forward(req, resp);
        } else if ("/edit".equals(path)) {
            toEditPage(req, resp);
        } else if ("/delete".equals(path)) {
            delete(req, resp);
        } else {
            toListPage(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String path = req.getPathInfo();
        if ("/add".equals(path)) {
            add(req, resp);
        } else if ("/edit".equals(path)) {
            update(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/user/list");
        }
    }

    /** 查询全部并转发到列表页 */
    private void toListPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("userList", userService.findAll());
        req.getRequestDispatcher("/WEB-INF/views/user-list.jsp").forward(req, resp);
    }

    /** 查询单个用户并转发到修改页 */
    private void toEditPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseId(req);
        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/user/list");
            return;
        }
        req.setAttribute("user", userService.findById(id));
        req.getRequestDispatcher("/WEB-INF/views/user-edit.jsp").forward(req, resp);
    }

    /** 执行新增 */
    private void add(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        userService.insert(buildUser(req));
        resp.sendRedirect(req.getContextPath() + "/user/list");
    }

    /** 执行修改 */
    private void update(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = parseId(req);
        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/user/list");
            return;
        }
        User user = buildUser(req);
        user.setId(id);
        userService.update(user);
        resp.sendRedirect(req.getContextPath() + "/user/list");
    }

    /** 执行删除 */
    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = parseId(req);
        if (id != null) {
            userService.deleteById(id);
        }
        resp.sendRedirect(req.getContextPath() + "/user/list");
    }

    /** 从请求参数中组装 User 对象（不含 id） */
    private User buildUser(HttpServletRequest req) {
        User user = new User();
        user.setUsername(req.getParameter("username"));
        user.setPassword(req.getParameter("password"));
        user.setRealName(req.getParameter("realName"));
        user.setGender(parseInt(req.getParameter("gender"), 0));
        user.setPhone(req.getParameter("phone"));
        user.setEmail(req.getParameter("email"));
        user.setStatus(parseInt(req.getParameter("status"), 1));
        return user;
    }

    /** 解析 id 参数，缺失或非法时返回 null，避免 NumberFormatException 直接 500 */
    private Long parseId(HttpServletRequest req) {
        String id = req.getParameter("id");
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        try {
            return Long.valueOf(id.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** 解析整型参数，缺失或非法时使用默认值，避免 NOT NULL 列写入 null */
    private Integer parseInt(String value, int defaultValue) {
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}
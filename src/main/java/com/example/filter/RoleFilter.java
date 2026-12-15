package com.example.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 角色权限过滤器（轻量版，不引入 Spring Security）。
 *
 * 规则：
 * 1. 只拦截 /student/*、/teacher/*、/admin/*、/user/* 四块业务路径；
 * 2. Session 中没有 loginRole -> 视为未登录，跳 /login；
 * 3. 已登录但角色与路径前缀不匹配 -> 展示 403.jsp；
 * 4. ADMIN 视为超级角色，可以进入任何前缀（后台管理需要跨模块查看）。
 *
 * 角色编码来自 t_role.role_code：ADMIN / TEACHER / STUDENT。
 */
@WebFilter(urlPatterns = {"/student/*", "/teacher/*", "/admin/*", "/user/*"})
public class RoleFilter implements Filter {

    /** Session 中保存角色编码的 key，与 LoginServlet 保持一致 */
    public static final String SESSION_ROLE = "loginRole";

    @Override
    public void init(FilterConfig filterConfig) {
        // 无需初始化
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 1. 未登录：跳登录页（getSession(false) 避免为匿名访问新建 Session）
        HttpSession session = req.getSession(false);
        Object loginRole = (session == null ? null : session.getAttribute(SESSION_ROLE));
        if (loginRole == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // 2. 已登录：判断角色是否匹配路径前缀
        //    注意：这里不能用 getServletPath()——在 "/user/*" 这类通配映射下它只会返回 "/user"，
        //    把后面的 /list 丢掉；用 getRequestURI() 去掉上下文路径才能拿到完整路径。
        String path = req.getRequestURI().substring(req.getContextPath().length());
        String requiredRole = requiredRole(path);
        if (requiredRole != null
                && !requiredRole.equals(loginRole)
                && !"ADMIN".equals(loginRole)) {
            // 角色不匹配：403 提示页，同时把需要的角色传过去方便页面提示
            resp.setStatus(HttpServletResponse.SC_FORBIDDEN);
            req.setAttribute("requiredRole", requiredRole);
            req.getRequestDispatcher("/WEB-INF/views/403.jsp").forward(req, resp);
            return;
        }

        // 3. 校验通过：放行
        chain.doFilter(request, response);
    }

    /**
     * 根据请求路径前缀推导访问该路径所需的角色编码。
     *
     * @param path 去掉上下文路径后的请求路径，例如 /student/home、/user/list
     * @return STUDENT / TEACHER / ADMIN；无法识别时返回 null（不限制）
     */
    private String requiredRole(String path) {
        if (path == null) {
            return null;
        }
        if (path.startsWith("/student/")) {
            return "STUDENT";
        }
        if (path.startsWith("/teacher/")) {
            return "TEACHER";
        }
        if (path.startsWith("/admin/")) {
            return "ADMIN";
        }
        // 用户管理属于后台功能，仅管理员可用（原型里的 /user/* 模块）
        if (path.startsWith("/user/")) {
            return "ADMIN";
        }
        return null;
    }

    @Override
    public void destroy() {
        // 无需销毁
    }
}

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
 * 登录拦截过滤器。
 * 拦截 /user/* 所有请求，Session 中没有 loginUser 就跳回登录页。
 */
@WebFilter(urlPatterns = "/user/*")
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // 无需初始化
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession();
        Object loginUser = session.getAttribute("loginUser");

        if (loginUser == null) {
            // 未登录：直接跳登录页，不再放行
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        // 已登录：放行
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // 无需销毁
    }
}
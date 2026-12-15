package com.example.controller;

import com.example.entity.User;
import com.example.service.StudyStatService;
import com.example.service.impl.StudyStatServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 学生端「错题本」控制器（阶段 6）。
 *
 * 路由：
 *   GET /student/wrong/list   错题列表（按题目去重，含错误次数与最近答错时间）
 *
 * 去重与聚合都在 SQL 里完成，本类只负责"取当前登录学生 → 调 Service → 转发 JSP"。
 * 「重练该错题」入口是 /student/practice/start?questionId=xx，由练习控制器处理，
 * 作答后写入的答题记录 source = 2（错题重做）。
 */
@WebServlet("/student/wrong/*")
public class StudentWrongServlet extends HttpServlet {

    private static final String VIEW_DIR = "/WEB-INF/views/student/";

    private final StudyStatService studyStatService = new StudyStatServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("wrongList", studyStatService.wrongList(user.getId()));
        req.getRequestDispatcher(VIEW_DIR + "wrong-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 错题本没有写操作，POST 一律回列表
        resp.sendRedirect(req.getContextPath() + "/student/wrong/list");
    }

    /** 当前登录用户，未登录返回 null（正常情况已被 RoleFilter 拦住） */
    private User currentUser(HttpServletRequest req) {
        Object value = req.getSession().getAttribute("loginUser");
        return (value instanceof User ? (User) value : null);
    }
}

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
 * 学生端「学习统计」控制器（阶段 6）。
 *
 * 路由：
 *   GET /student/stat/list   学习统计页：总览 + 薄弱知识点推荐 + 按知识点正确率排行 + 近 7 天答题量
 *
 * 页面需要的 4 组数据全部在 Service 层组装好，Controller 不做任何计算，
 * JSP 也只负责展示，不写业务逻辑。
 */
@WebServlet("/student/stat/*")
public class StudentStatServlet extends HttpServlet {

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
        Long userId = user.getId();
        req.setAttribute("overview", studyStatService.overview(userId));
        req.setAttribute("weakList", studyStatService.weakKpList(userId));
        req.setAttribute("kpStats", studyStatService.kpStats(userId));
        req.setAttribute("dailyStats", studyStatService.dailyStats(userId));
        req.getRequestDispatcher(VIEW_DIR + "stat.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        // 统计页只读，POST 一律回列表
        resp.sendRedirect(req.getContextPath() + "/student/stat/list");
    }

    /** 当前登录用户，未登录返回 null（正常情况已被 RoleFilter 拦住） */
    private User currentUser(HttpServletRequest req) {
        Object value = req.getSession().getAttribute("loginUser");
        return (value instanceof User ? (User) value : null);
    }
}

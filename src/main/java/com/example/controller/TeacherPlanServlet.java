package com.example.controller;

import com.example.entity.User;
import com.example.service.StudyPlanService;
import com.example.service.impl.StudyPlanServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 教师端「学习计划查看」控制器（阶段 7，P1 可选功能）。
 *
 * 路由：
 *   GET /teacher/plan/list   查看"我所教课程"下学生的学习任务完成情况（只读列表）
 *
 * 教师只能看，不能替学生改状态，因此本类只有查询，没有任何写操作。
 */
@WebServlet("/teacher/plan/*")
public class TeacherPlanServlet extends HttpServlet {

    private static final String VIEW_DIR = "/WEB-INF/views/teacher/";

    private final StudyPlanService studyPlanService = new StudyPlanServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("taskList", studyPlanService.teacherTaskList(user.getId()));
        req.getRequestDispatcher(VIEW_DIR + "plan-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/teacher/plan/list");
    }

    /** 当前登录用户，未登录返回 null（正常情况已被 RoleFilter 拦住） */
    private User currentUser(HttpServletRequest req) {
        Object value = req.getSession().getAttribute("loginUser");
        return (value instanceof User ? (User) value : null);
    }
}

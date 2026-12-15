package com.example.controller;

import com.example.entity.User;
import com.example.service.PracticeService;
import com.example.service.StudyPlanService;
import com.example.service.impl.PracticeServiceImpl;
import com.example.service.impl.StudyPlanServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

/**
 * 学生端「学习计划」控制器（阶段 7）。
 *
 * 路由（通配映射 + getPathInfo() 分发）：
 *   GET  /student/plan/list    任务列表，?status=0 只看未完成、?status=1 只看已完成，缺省全部
 *   GET  /student/plan/add     新增页（选知识点 + 日期）
 *   POST /student/plan/add     执行新增
 *   POST /student/plan/done    标记完成
 *   POST /student/plan/delete  删除
 *
 * 说明：提示词里的"计划（选知识点 + 日期）"在本库对应 t_study_task 一条任务；
 * 计划与任务的对应关系、默认计划的自动维护都在 StudyPlanService 里，本类不管业务。
 */
@WebServlet("/student/plan/*")
public class StudentPlanServlet extends HttpServlet {

    private static final String VIEW_DIR = "/WEB-INF/views/student/";

    private final StudyPlanService studyPlanService = new StudyPlanServiceImpl();
    private final PracticeService practiceService = new PracticeServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if ("/add".equals(pathInfo(req))) {
            showAdd(req, resp);
        } else {
            showList(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String path = pathInfo(req);
        if ("/add".equals(path)) {
            add(req, resp);
        } else if ("/done".equals(path)) {
            done(req, resp);
        } else if ("/delete".equals(path)) {
            delete(req, resp);
        } else {
            resp.sendRedirect(contextPath(req) + "/student/plan/list");
        }
    }

    /** 任务列表：状态筛选 + 按计划日期升序 */
    private void showList(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(contextPath(req) + "/login");
            return;
        }
        String statusText = req.getParameter("status");
        Integer status = ("0".equals(statusText) || "1".equals(statusText)) ? Integer.valueOf(statusText) : null;
        req.setAttribute("taskList", studyPlanService.taskList(user.getId(), status));
        req.setAttribute("status", statusText);
        req.getRequestDispatcher(VIEW_DIR + "plan-list.jsp").forward(req, resp);
    }

    /** 新增页：知识点按课程分组（复用练习模块的分组查询），用 optgroup 渲染下拉 */
    private void showAdd(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("courseKpMap", practiceService.loadCourseKpMap());
        req.getRequestDispatcher(VIEW_DIR + "plan-add.jsp").forward(req, resp);
    }

    /** 执行新增：参数校验在边界做，业务校验（知识点是否存在等）由 Service 抛异常带回页面 */
    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(contextPath(req) + "/login");
            return;
        }
        Long kpId = parseLong(req.getParameter("kpId"));
        String title = trim(req.getParameter("taskTitle"));
        String remark = trim(req.getParameter("remark"));
        LocalDate planDate = parseDate(req.getParameter("planDate"));
        if (title.length() > 100 || remark.length() > 255) {
            forwardAddWithError(req, resp, "任务标题最长 100 字，备注最长 255 字");
            return;
        }
        if (planDate == null) {
            forwardAddWithError(req, resp, "请填写正确的计划日期（yyyy-MM-dd）");
            return;
        }
        try {
            studyPlanService.addTask(user.getId(), kpId, title, planDate, remark);
        } catch (IllegalArgumentException e) {
            forwardAddWithError(req, resp, e.getMessage());
            return;
        }
        resp.sendRedirect(contextPath(req) + "/student/plan/list?msg=addOk");
    }

    /** 标记完成：只能操作自己的任务，归属校验在 Service */
    private void done(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(contextPath(req) + "/login");
            return;
        }
        boolean ok = studyPlanService.finishTask(parseLong(req.getParameter("id")), user.getId());
        resp.sendRedirect(contextPath(req) + "/student/plan/list?" + (ok ? "msg=doneOk" : "error=notFound"));
    }

    /** 删除任务：只能删除自己的任务 */
    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = currentUser(req);
        if (user == null) {
            resp.sendRedirect(contextPath(req) + "/login");
            return;
        }
        boolean ok = studyPlanService.deleteTask(parseLong(req.getParameter("id")), user.getId());
        resp.sendRedirect(contextPath(req) + "/student/plan/list?" + (ok ? "msg=deleteOk" : "error=notFound"));
    }

    /** 新增失败：回到新增页并保留用户已填内容（JSP 用 ${param.xxx} 回显） */
    private void forwardAddWithError(HttpServletRequest req, HttpServletResponse resp, String error)
            throws ServletException, IOException {
        req.setAttribute("error", error);
        showAdd(req, resp);
    }

    /** 解析日期，非法或为空返回 null */
    private LocalDate parseDate(String value) {
        try {
            return (value == null || value.trim().isEmpty() ? null : LocalDate.parse(value.trim()));
        } catch (Exception e) {
            return null;
        }
    }

    /** 解析 Long，非法返回 null */
    private Long parseLong(String value) {
        try {
            return (value == null || value.trim().isEmpty() ? null : Long.valueOf(value.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** 去首尾空格，null 转为空串 */
    private String trim(String value) {
        return (value == null ? "" : value.trim());
    }

    /** 当前登录用户 */
    private User currentUser(HttpServletRequest req) {
        Object value = req.getSession().getAttribute("loginUser");
        return (value instanceof User ? (User) value : null);
    }

    /** 取路径后缀 */
    private String pathInfo(HttpServletRequest req) {
        String path = req.getPathInfo();
        return (path == null ? "" : path);
    }

    /** 上下文路径 */
    private String contextPath(HttpServletRequest req) {
        return req.getContextPath();
    }
}

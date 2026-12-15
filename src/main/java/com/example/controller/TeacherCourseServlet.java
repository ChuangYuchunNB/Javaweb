package com.example.controller;

import com.example.entity.Course;
import com.example.entity.User;
import com.example.service.CourseService;
import com.example.service.KnowledgePointService;
import com.example.service.impl.CourseServiceImpl;
import com.example.service.impl.KnowledgePointServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 教师端「课程管理」控制器。
 *
 * 路由（@WebServlet 通配 + getPathInfo() 二级分发，沿用 UserServlet 的分发范式）：
 *   GET  /teacher/course/list     课程列表
 *   GET  /teacher/course/add      新增页
 *   POST /teacher/course/add      执行新增
 *   GET  /teacher/course/edit     修改页
 *   POST /teacher/course/edit     执行修改
 *   POST /teacher/course/delete   执行删除（课程下还有知识点时拒绝删除）
 *
 * 删除用 POST 而不是 GET：GET 删除会被浏览器预取、爬虫或误点触发，属于危险操作。
 */
@WebServlet("/teacher/course/*")
public class TeacherCourseServlet extends HttpServlet {

    private final CourseService courseService = new CourseServiceImpl();
    private final KnowledgePointService knowledgePointService = new KnowledgePointServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = pathInfo(req);
        if ("/add".equals(path)) {
            toAddPage(req, resp);
        } else if ("/edit".equals(path)) {
            toEditPage(req, resp);
        } else {
            list(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String path = pathInfo(req);
        if ("/add".equals(path)) {
            add(req, resp);
        } else if ("/edit".equals(path)) {
            update(req, resp);
        } else if ("/delete".equals(path)) {
            delete(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list");
        }
    }

    /** 课程列表：一次性查出全部课程，交给 JSP 渲染 */
    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("courseList", courseService.findAll());
        req.getRequestDispatcher("/WEB-INF/views/teacher/course-list.jsp").forward(req, resp);
    }

    /** 打开新增页 */
    private void toAddPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/teacher/course-add.jsp").forward(req, resp);
    }

    /** 打开修改页：先按 id 查出课程，查不到回列表并提示 */
    private void toEditPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseLong(req.getParameter("id"));
        Course course = (id == null ? null : courseService.findById(id));
        if (course == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?error=notFound");
            return;
        }
        req.setAttribute("course", course);
        req.getRequestDispatcher("/WEB-INF/views/teacher/course-edit.jsp").forward(req, resp);
    }

    /** 执行新增：必填校验 + 课程编码唯一性校验 */
    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String code = trim(req.getParameter("courseCode"));
        String name = trim(req.getParameter("courseName"));
        if (code.isEmpty() || name.isEmpty()) {
            forwardWithError(req, resp, "/WEB-INF/views/teacher/course-add.jsp",
                    "课程编码和课程名称不能为空");
            return;
        }
        if (courseService.findByCourseCode(code) != null) {
            forwardWithError(req, resp, "/WEB-INF/views/teacher/course-add.jsp",
                    "课程编码已存在：" + code);
            return;
        }
        Course course = new Course();
        course.setCourseCode(code);
        course.setCourseName(name);
        course.setDescription(trim(req.getParameter("description")));
        course.setStatus(parseInt(req.getParameter("status"), 1));
        course.setCreateUserId(currentUserId(req));
        courseService.insert(course);
        resp.sendRedirect(req.getContextPath() + "/teacher/course/list?msg=addOk");
    }

    /** 执行修改：课程编码若被别人占用则拒绝 */
    private void update(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseLong(req.getParameter("id"));
        Course course = (id == null ? null : courseService.findById(id));
        if (course == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?error=notFound");
            return;
        }
        String code = trim(req.getParameter("courseCode"));
        String name = trim(req.getParameter("courseName"));
        if (code.isEmpty() || name.isEmpty()) {
            resp.sendRedirect(req.getContextPath()
                    + "/teacher/course/edit?id=" + id + "&error=required");
            return;
        }
        Course same = courseService.findByCourseCode(code);
        if (same != null && !same.getId().equals(id)) {
            resp.sendRedirect(req.getContextPath()
                    + "/teacher/course/edit?id=" + id + "&error=codeExists");
            return;
        }
        course.setCourseCode(code);
        course.setCourseName(name);
        course.setDescription(trim(req.getParameter("description")));
        course.setStatus(parseInt(req.getParameter("status"), 1));
        courseService.update(course);
        resp.sendRedirect(req.getContextPath() + "/teacher/course/list?msg=editOk");
    }

    /**
     * 执行删除。
     * 策略说明：课程与知识点是一对多关系，直接物理级联删除风险太大，
     * 因此采用「有知识点则禁止删除」——先统计知识点数量，大于 0 就回列表提示。
     * 另外课程可能已被题目表引用（外键 RESTRICT），这里用 try-catch 兜住，避免直接 500。
     */
    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = parseLong(req.getParameter("id"));
        if (id == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?error=notFound");
            return;
        }
        if (knowledgePointService.countByCourseId(id) > 0) {
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?error=hasKp");
            return;
        }
        try {
            courseService.deleteById(id);
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?msg=deleteOk");
        } catch (RuntimeException e) {
            // 外键 RESTRICT（例如已被题目引用）时会抛异常，转成友好提示
            resp.sendRedirect(req.getContextPath() + "/teacher/course/list?error=inUse");
        }
    }

    /** 取路径后缀，例如 /teacher/course/list -> /list */
    private String pathInfo(HttpServletRequest req) {
        String path = req.getPathInfo();
        return (path == null ? "" : path);
    }

    /** 转发回表单页并带上错误提示 */
    private void forwardWithError(HttpServletRequest req, HttpServletResponse resp,
                                  String jsp, String message)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.getRequestDispatcher(jsp).forward(req, resp);
    }

    /** 当前登录用户 id，未登录时返回 null（新增课程允许创建人为空） */
    private Long currentUserId(HttpServletRequest req) {
        Object obj = req.getSession().getAttribute("loginUser");
        return (obj instanceof User ? ((User) obj).getId() : null);
    }

    /** 去空格，null 变空串，避免把 "null" 写进库 */
    private String trim(String value) {
        return (value == null ? "" : value.trim());
    }

    /** 解析 Long，非法返回 null */
    private Long parseLong(String value) {
        try {
            return (value == null || value.trim().isEmpty() ? null : Long.valueOf(value.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** 解析 Integer，非法或缺失时用默认值 */
    private Integer parseInt(String value, int defaultValue) {
        try {
            return (value == null || value.trim().isEmpty() ? defaultValue
                    : Integer.valueOf(value.trim()));
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

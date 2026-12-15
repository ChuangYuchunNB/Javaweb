package com.example.controller;

import com.example.entity.Course;
import com.example.entity.KnowledgePoint;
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
 * 教师端「知识点管理」控制器。
 *
 * 路由：
 *   GET  /teacher/kp/list     某课程下的知识点列表（不带 courseId 时展示课程选择）
 *   GET  /teacher/kp/add      新增页
 *   POST /teacher/kp/add      执行新增
 *   GET  /teacher/kp/edit     修改页
 *   POST /teacher/kp/edit     执行修改
 *   POST /teacher/kp/delete   执行删除
 *
 * 知识点从属于课程（t_knowledge_point.course_id），所以列表页必须带 courseId。
 * 表结构里 parent_id 为 NOT NULL DEFAULT 0（0 表示根节点），新增统一写 0，本期不做多级树。
 */
@WebServlet("/teacher/kp/*")
public class TeacherKpServlet extends HttpServlet {

    private final KnowledgePointService knowledgePointService = new KnowledgePointServiceImpl();
    private final CourseService courseService = new CourseServiceImpl();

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
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list");
        }
    }

    /**
     * 知识点列表。
     * 带 courseId：展示该课程的知识点；
     * 不带 courseId：只把课程列表传过去，由 JSP 提示"请先选择课程"。
     */
    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long courseId = parseLong(req.getParameter("courseId"));
        req.setAttribute("courseList", courseService.findAll());
        if (courseId != null) {
            Course course = courseService.findById(courseId);
            if (course != null) {
                req.setAttribute("currentCourse", course);
                req.setAttribute("kpList", knowledgePointService.findByCourseId(courseId));
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/teacher/kp-list.jsp").forward(req, resp);
    }

    /** 打开新增页：必须带合法的 courseId */
    private void toAddPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Course course = loadCourse(req);
        if (course == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list?error=notFound");
            return;
        }
        req.setAttribute("currentCourse", course);
        req.getRequestDispatcher("/WEB-INF/views/teacher/kp-add.jsp").forward(req, resp);
    }

    /** 打开修改页：按 id 查知识点，再查出它所属课程用于面包屑 */
    private void toEditPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseLong(req.getParameter("id"));
        KnowledgePoint kp = (id == null ? null : knowledgePointService.findById(id));
        if (kp == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list?error=notFound");
            return;
        }
        req.setAttribute("kp", kp);
        req.setAttribute("currentCourse", courseService.findById(kp.getCourseId()));
        req.getRequestDispatcher("/WEB-INF/views/teacher/kp-edit.jsp").forward(req, resp);
    }

    /** 执行新增：知识点名称必填，parentId 固定写 0（根节点） */
    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Course course = loadCourse(req);
        if (course == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list?error=notFound");
            return;
        }
        String name = trim(req.getParameter("kpName"));
        if (name.isEmpty()) {
            req.setAttribute("currentCourse", course);
            req.setAttribute("error", "知识点名称不能为空");
            req.getRequestDispatcher("/WEB-INF/views/teacher/kp-add.jsp").forward(req, resp);
            return;
        }
        KnowledgePoint kp = new KnowledgePoint();
        kp.setCourseId(course.getId());
        kp.setParentId(0L);
        kp.setKpName(name);
        fillEditableFields(kp, req);
        knowledgePointService.insert(kp);
        resp.sendRedirect(req.getContextPath()
                + "/teacher/kp/list?courseId=" + course.getId() + "&msg=addOk");
    }

    /** 执行修改：课程归属与父节点保持不变，只改可编辑字段 */
    private void update(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseLong(req.getParameter("id"));
        KnowledgePoint kp = (id == null ? null : knowledgePointService.findById(id));
        if (kp == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list?error=notFound");
            return;
        }
        String name = trim(req.getParameter("kpName"));
        if (name.isEmpty()) {
            resp.sendRedirect(req.getContextPath()
                    + "/teacher/kp/edit?id=" + id + "&error=required");
            return;
        }
        kp.setKpName(name);
        fillEditableFields(kp, req);
        knowledgePointService.update(kp);
        resp.sendRedirect(req.getContextPath()
                + "/teacher/kp/list?courseId=" + kp.getCourseId() + "&msg=editOk");
    }

    /** 执行删除：可能被题目引用（外键 RESTRICT），用 try-catch 转成友好提示 */
    private void delete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long id = parseLong(req.getParameter("id"));
        KnowledgePoint kp = (id == null ? null : knowledgePointService.findById(id));
        if (kp == null) {
            resp.sendRedirect(req.getContextPath() + "/teacher/kp/list?error=notFound");
            return;
        }
        Long courseId = kp.getCourseId();
        try {
            knowledgePointService.deleteById(id);
            resp.sendRedirect(req.getContextPath()
                    + "/teacher/kp/list?courseId=" + courseId + "&msg=deleteOk");
        } catch (RuntimeException e) {
            resp.sendRedirect(req.getContextPath()
                    + "/teacher/kp/list?courseId=" + courseId + "&error=inUse");
        }
    }

    /** 把表单里可编辑的四个字段写进实体（新增与修改共用） */
    private void fillEditableFields(KnowledgePoint kp, HttpServletRequest req) {
        kp.setKpCode(trim(req.getParameter("kpCode")));
        kp.setDescription(trim(req.getParameter("description")));
        kp.setDifficulty(clampDifficulty(parseInt(req.getParameter("difficulty"), 1)));
        kp.setSortNo(parseInt(req.getParameter("sortNo"), 0));
        kp.setStatus(parseInt(req.getParameter("status"), 1));
    }

    /** 难度限定在 1~5，越界时回到 1 */
    private Integer clampDifficulty(Integer difficulty) {
        if (difficulty == null || difficulty < 1 || difficulty > 5) {
            return 1;
        }
        return difficulty;
    }

    /** 按 courseId 参数加载课程，缺失或不存在返回 null */
    private Course loadCourse(HttpServletRequest req) {
        Long courseId = parseLong(req.getParameter("courseId"));
        return (courseId == null ? null : courseService.findById(courseId));
    }

    /** 取路径后缀，例如 /teacher/kp/list -> /list */
    private String pathInfo(HttpServletRequest req) {
        String path = req.getPathInfo();
        return (path == null ? "" : path);
    }

    /** 去空格，null 变空串 */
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

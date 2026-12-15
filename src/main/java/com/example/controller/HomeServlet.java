package com.example.controller;

import com.example.entity.User;
import com.example.service.StudentHomeService;
import com.example.service.impl.StudentHomeServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 角色首页控制器。
 * 一个 Servlet 同时映射三个路径，靠 getServletPath() 决定转发到哪个 JSP：
 *   /student/home -> WEB-INF/views/student/home.jsp
 *   /teacher/home -> WEB-INF/views/teacher/home.jsp
 *   /admin/home   -> WEB-INF/views/admin/home.jsp
 * 三个页面都在 WEB-INF 下，只能由这里转发访问，不能被浏览器直接打开。
 *
 * 阶段 7：学生首页不再是纯占位页，进入前由 StudentHomeService 把
 * "今日待办 / 最近一次练习正确率 / 薄弱知识点 Top1" 组装成一个 Map（request 属性 home），
 * JSP 里只取值、不写逻辑。
 */
@WebServlet(urlPatterns = {"/student/home", "/teacher/home", "/admin/home"})
public class HomeServlet extends HttpServlet {

    private final StudentHomeService studentHomeService = new StudentHomeServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // servletPath 形如 /student/home，截取中间那段作为目录名
        String servletPath = req.getServletPath();
        String roleDir = servletPath.substring(1, servletPath.lastIndexOf('/'));
        if ("student".equals(roleDir)) {
            Object value = req.getSession().getAttribute("loginUser");
            if (value instanceof User) {
                req.setAttribute("home", studentHomeService.buildHomeData(((User) value).getId()));
            }
        }
        req.getRequestDispatcher("/WEB-INF/views/" + roleDir + "/home.jsp").forward(req, resp);
    }
}

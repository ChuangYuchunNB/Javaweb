<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%--
    根路径访问入口：直接重定向到登录页
--%>
<%
    response.sendRedirect(request.getContextPath() + "/login");
%>
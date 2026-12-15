<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>管理员首页</title>
</head>
<body>
<%-- 统一页面头：显示当前用户与角色，右侧退出登录 --%>
<div style="border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 16px;">
    <strong>智能学习辅助系统</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <span style="float: right;">
        <a href="${pageContext.request.contextPath}/logout">退出登录</a>
    </span>
</div>

<%-- 管理员菜单：用户管理 + 教师端的课程/知识点管理（ADMIN 可跨模块访问） --%>
<c:choose>
    <c:when test="${sessionScope.loginRole == 'ADMIN'}">
        <div style="margin-bottom: 16px;">
            菜单：
            <a href="${pageContext.request.contextPath}/user/list">用户管理</a>
            ｜<a href="${pageContext.request.contextPath}/teacher/course/list">课程管理</a>
            ｜<a href="${pageContext.request.contextPath}/teacher/kp/list">知识点管理</a>
        </div>
    </c:when>
    <c:otherwise>
        <div style="color: #c00; margin-bottom: 16px;">当前账号不是管理员角色。</div>
    </c:otherwise>
</c:choose>

<h3>管理员首页</h3>
<p>管理员可跨模块访问学生端与教师端页面（RoleFilter 对 ADMIN 放行）。</p>
<p>用户管理沿用原型里已有的 <code>/user/list</code>，增删改查逻辑未改动。</p>
</body>
</html>

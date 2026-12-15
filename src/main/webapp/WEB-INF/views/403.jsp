<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>403 无权访问</title>
</head>
<body>
<h2>403 无权访问</h2>

<p>当前登录账号：<strong>${sessionScope.loginUser.realName}</strong>（角色：${sessionScope.loginRoleName}）</p>
<p>该页面需要 <strong>${requiredRole}</strong> 角色才能访问，你的角色没有权限。</p>

<%-- 按当前角色给出"回自己首页"的入口 --%>
<c:choose>
    <c:when test="${sessionScope.loginRole == 'ADMIN'}">
        <p><a href="${pageContext.request.contextPath}/admin/home">返回管理员首页</a></p>
    </c:when>
    <c:when test="${sessionScope.loginRole == 'TEACHER'}">
        <p><a href="${pageContext.request.contextPath}/teacher/home">返回教师首页</a></p>
    </c:when>
    <c:when test="${sessionScope.loginRole == 'STUDENT'}">
        <p><a href="${pageContext.request.contextPath}/student/home">返回学生首页</a></p>
    </c:when>
    <c:otherwise>
        <p><a href="${pageContext.request.contextPath}/login">重新登录</a></p>
    </c:otherwise>
</c:choose>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>教师首页</title>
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

<%-- 教师菜单：课程管理、知识点管理已可用 --%>
<c:choose>
    <c:when test="${sessionScope.loginRole == 'TEACHER'}">
        <div style="margin-bottom: 16px;">
            菜单：
            <a href="${pageContext.request.contextPath}/teacher/course/list">课程管理</a>
            ｜<a href="${pageContext.request.contextPath}/teacher/kp/list">知识点管理</a>
            ｜<a href="${pageContext.request.contextPath}/teacher/plan/list">学生学习计划</a>
        </div>
    </c:when>
    <c:otherwise>
        <div style="color: #c00; margin-bottom: 16px;">当前账号不是教师角色。</div>
    </c:otherwise>
</c:choose>

<h3>教师首页</h3>
<p>在这里维护课程与课程下的知识点；阶段 5 会加入题库维护入口。</p>
</body>
</html>

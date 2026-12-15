<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>新增课程</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .err { color: #c00; margin: 8px 0; }
        label { display: inline-block; width: 90px; }
        input[type=text], textarea { width: 320px; }
    </style>
</head>
<body>

<%-- 统一菜单：课程管理 / 知识点管理 / 退出登录 --%>
<div class="nav">
    <strong>智能学习辅助系统 · 教师端</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <a href="${pageContext.request.contextPath}/teacher/home">首页</a>
    <a href="${pageContext.request.contextPath}/teacher/course/list">课程管理</a>
    <a href="${pageContext.request.contextPath}/teacher/kp/list">知识点管理</a>
    <a href="${pageContext.request.contextPath}/teacher/plan/list">学生学习计划</a>
    <a href="${pageContext.request.contextPath}/logout">退出登录</a>
</div>

<h3>新增课程</h3>

<%-- 后端校验失败时的提示（后端判空/唯一性，前端 required 只做第一道拦截） --%>
<c:if test="${not empty error}"><div class="err">${error}</div></c:if>

<form action="${pageContext.request.contextPath}/teacher/course/add" method="post">
    <p>
        <label>课程编码 *</label>
        <input type="text" name="courseCode" maxlength="32" required value="${param.courseCode}">
        <span style="color:#888;">唯一，最多 32 字符</span>
    </p>
    <p>
        <label>课程名称 *</label>
        <input type="text" name="courseName" maxlength="100" required value="${param.courseName}">
    </p>
    <p>
        <label>课程简介</label>
        <textarea name="description" rows="4" maxlength="500">${param.description}</textarea>
    </p>
    <p>
        <label>状态</label>
        <select name="status">
            <option value="1">启用</option>
            <option value="0">停用</option>
        </select>
    </p>
    <p>
        <button type="submit">保存</button>
        <a href="${pageContext.request.contextPath}/teacher/course/list">返回列表</a>
    </p>
</form>

</body>
</html>

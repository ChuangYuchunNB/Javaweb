<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>修改课程</title>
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

<h3>修改课程</h3>

<%-- 修改失败时后端用重定向带回 error 参数，页面重新从库里取值并提示 --%>
<c:if test="${param.error == 'required'}"><div class="err">课程编码和课程名称不能为空</div></c:if>
<c:if test="${param.error == 'codeExists'}"><div class="err">课程编码已被其他课程占用</div></c:if>

<form action="${pageContext.request.contextPath}/teacher/course/edit" method="post">
    <input type="hidden" name="id" value="${course.id}">
    <p>
        <label>课程编码 *</label>
        <input type="text" name="courseCode" maxlength="32" required value="${course.courseCode}">
    </p>
    <p>
        <label>课程名称 *</label>
        <input type="text" name="courseName" maxlength="100" required value="${course.courseName}">
    </p>
    <p>
        <label>课程简介</label>
        <textarea name="description" rows="4" maxlength="500">${course.description}</textarea>
    </p>
    <p>
        <label>状态</label>
        <select name="status">
            <option value="1" ${course.status == 1 ? 'selected' : ''}>启用</option>
            <option value="0" ${course.status == 0 ? 'selected' : ''}>停用</option>
        </select>
    </p>
    <p>
        <button type="submit">保存</button>
        <a href="${pageContext.request.contextPath}/teacher/course/list">返回列表</a>
    </p>
</form>

</body>
</html>

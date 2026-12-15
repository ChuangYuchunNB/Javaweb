<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>新增知识点</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .err { color: #c00; margin: 8px 0; }
        label { display: inline-block; width: 90px; }
        input[type=text], input[type=number], textarea { width: 320px; }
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

<h3>新增知识点：${currentCourse.courseName}</h3>

<c:if test="${not empty error}"><div class="err">${error}</div></c:if>

<form action="${pageContext.request.contextPath}/teacher/kp/add" method="post">
    <%-- 知识点必须挂在某门课程下，courseId 用隐藏域带回 --%>
    <input type="hidden" name="courseId" value="${currentCourse.id}">
    <p>
        <label>知识点名称 *</label>
        <input type="text" name="kpName" maxlength="100" required value="${param.kpName}">
    </p>
    <p>
        <label>知识点编码</label>
        <input type="text" name="kpCode" maxlength="32" value="${param.kpCode}">
        <span style="color:#888;">可选</span>
    </p>
    <p>
        <label>难度</label>
        <select name="difficulty">
            <option value="1">简单</option>
            <option value="2">较易</option>
            <option value="3">中等</option>
            <option value="4">较难</option>
            <option value="5">困难</option>
        </select>
    </p>
    <p>
        <label>排序号</label>
        <input type="number" name="sortNo" value="0" min="0">
        <span style="color:#888;">同级按此升序排列</span>
    </p>
    <p>
        <label>说明</label>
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
        <a href="${pageContext.request.contextPath}/teacher/kp/list?courseId=${currentCourse.id}">返回列表</a>
    </p>
</form>

</body>
</html>

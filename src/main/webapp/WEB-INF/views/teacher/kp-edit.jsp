<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>修改知识点</title>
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

<h3>修改知识点（所属课程：${currentCourse.courseName}）</h3>

<c:if test="${param.error == 'required'}"><div class="err">知识点名称不能为空</div></c:if>

<form action="${pageContext.request.contextPath}/teacher/kp/edit" method="post">
    <input type="hidden" name="id" value="${kp.id}">
    <p>
        <label>知识点名称 *</label>
        <input type="text" name="kpName" maxlength="100" required value="${kp.kpName}">
    </p>
    <p>
        <label>知识点编码</label>
        <input type="text" name="kpCode" maxlength="32" value="${kp.kpCode}">
    </p>
    <p>
        <label>难度</label>
        <select name="difficulty">
            <option value="1" ${kp.difficulty == 1 ? 'selected' : ''}>简单</option>
            <option value="2" ${kp.difficulty == 2 ? 'selected' : ''}>较易</option>
            <option value="3" ${kp.difficulty == 3 ? 'selected' : ''}>中等</option>
            <option value="4" ${kp.difficulty == 4 ? 'selected' : ''}>较难</option>
            <option value="5" ${kp.difficulty == 5 ? 'selected' : ''}>困难</option>
        </select>
    </p>
    <p>
        <label>排序号</label>
        <input type="number" name="sortNo" value="${kp.sortNo}" min="0">
    </p>
    <p>
        <label>说明</label>
        <textarea name="description" rows="4" maxlength="500">${kp.description}</textarea>
    </p>
    <p>
        <label>状态</label>
        <select name="status">
            <option value="1" ${kp.status == 1 ? 'selected' : ''}>启用</option>
            <option value="0" ${kp.status == 0 ? 'selected' : ''}>停用</option>
        </select>
    </p>
    <p>
        <button type="submit">保存</button>
        <a href="${pageContext.request.contextPath}/teacher/kp/list?courseId=${kp.courseId}">返回列表</a>
    </p>
</form>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>学生学习计划</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; margin-top: 12px; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .tip { color: #888; }
        .done { color: #080; }
        .todo { color: #b25b00; }
    </style>
</head>
<body>

<div class="nav">
    <strong>智能学习辅助系统 · 教师端</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <a href="${ctx}/teacher/home">首页</a>
    <a href="${ctx}/teacher/course/list">课程管理</a>
    <a href="${ctx}/teacher/kp/list">知识点管理</a>
    <a href="${ctx}/teacher/plan/list">学生学习计划</a>
    <a href="${ctx}/logout">退出登录</a>
</div>

<h3>学生学习计划完成情况</h3>
<p class="tip">这里只展示你所教课程关联知识点的学习计划，按最近计划日期排序；列表为只读，不能代学生修改。</p>

<table>
    <tr>
        <th>学生</th>
        <th>任务标题</th>
        <th>课程 / 知识点</th>
        <th>计划日期</th>
        <th>状态</th>
        <th>完成时间</th>
    </tr>
    <c:forEach var="task" items="${taskList}">
        <tr>
            <td><c:out value="${task.studentName}"/></td>
            <td><c:out value="${task.taskTitle}"/></td>
            <td>${task.courseName} / ${task.kpName}</td>
            <td>${task.planDate}</td>
            <td class="${task.status == 1 ? 'done' : 'todo'}">${task.status == 1 ? '已完成' : '未完成'}</td>
            <td>${empty task.finishTime ? '—' : task.finishTime}</td>
        </tr>
    </c:forEach>
    <c:if test="${empty taskList}">
        <tr><td colspan="6" class="tip">你所教课程下暂无学生学习计划。</td></tr>
    </c:if>
</table>

</body>
</html>

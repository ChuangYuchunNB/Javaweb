<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>我的学习计划</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; margin-top: 12px; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; vertical-align: top; }
        th { background: #f2f6fa; }
        .ok { color: #080; margin: 8px 0; }
        .err { color: #c00; margin: 8px 0; }
        .tip { color: #888; }
        .done { color: #080; }
        .todo { color: #b25b00; }
        .inline { display: inline; margin-left: 6px; }
        .filter { margin: 12px 0; }
    </style>
</head>
<body>
<div class="nav">
    <strong>智能学习辅助系统 · 学生端</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <a href="${ctx}/student/home">首页</a>
    <a href="${ctx}/student/practice/list">在线练习</a>
    <a href="${ctx}/student/wrong/list">错题本</a>
    <a href="${ctx}/student/stat/list">学习统计</a>
    <a href="${ctx}/student/plan/list">学习计划</a>
    <a href="${ctx}/logout">退出登录</a>
</div>

<c:if test="${param.msg == 'addOk'}"><div class="ok">学习计划新增成功。</div></c:if>
<c:if test="${param.msg == 'doneOk'}"><div class="ok">已标记为完成。</div></c:if>
<c:if test="${param.msg == 'deleteOk'}"><div class="ok">学习计划已删除。</div></c:if>
<c:if test="${param.error == 'notFound'}"><div class="err">任务不存在，或你无权操作该任务。</div></c:if>

<h3>我的学习计划</h3>
<p><a href="${ctx}/student/plan/add">+ 新增学习计划</a></p>
<form class="filter" method="get" action="${ctx}/student/plan/list">
    <label>完成状态：
        <select name="status">
            <option value="">全部</option>
            <option value="0" ${status == '0' ? 'selected' : ''}>未完成</option>
            <option value="1" ${status == '1' ? 'selected' : ''}>已完成</option>
        </select>
    </label>
    <button type="submit">筛选</button>
</form>

<table>
    <tr>
        <th>计划日期</th><th>任务标题</th><th>课程 / 知识点</th><th>状态</th>
        <th>完成时间</th><th>备注</th><th>操作</th>
    </tr>
    <c:forEach var="task" items="${taskList}">
        <tr>
            <td>${task.planDate}</td>
            <td><c:out value="${task.taskTitle}"/></td>
            <td>${task.courseName} / ${task.kpName}</td>
            <td class="${task.status == 1 ? 'done' : 'todo'}">${task.status == 1 ? '已完成' : '未完成'}</td>
            <td>${empty task.finishTime ? '—' : task.finishTime}</td>
            <td><c:out value="${empty task.remark ? '—' : task.remark}"/></td>
            <td>
                <c:if test="${task.status == 0}">
                    <form class="inline" method="post" action="${ctx}/student/plan/done">
                        <input type="hidden" name="id" value="${task.id}">
                        <button type="submit">标记完成</button>
                    </form>
                </c:if>
                <form class="inline" method="post" action="${ctx}/student/plan/delete"
                      onsubmit="return confirm('确定删除这条学习计划吗？');">
                    <input type="hidden" name="id" value="${task.id}">
                    <button type="submit">删除</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty taskList}">
        <tr><td colspan="7" class="tip">当前筛选条件下暂无学习计划。</td></tr>
    </c:if>
</table>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>学生首页</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .cards { margin: 16px 0; }
        .card { display: inline-block; border: 1px solid #ddd; border-radius: 4px; padding: 12px 20px; margin-right: 12px; text-align: center; vertical-align: top; }
        .card b { display: block; font-size: 22px; margin-top: 6px; }
        .card .small { font-size: 15px; }
        .box { border: 1px solid #eee; padding: 12px 16px; margin-bottom: 16px; }
        .box h4 { margin: 0 0 10px; }
        .weak { background: #fff8e1; border-color: #f0ad4e; }
        .tip { color: #888; }
        .done { color: #888; text-decoration: line-through; }
    </style>
</head>
<body>

<%-- 学生端统一菜单 --%>
<div class="nav">
    <strong>智能学习辅助系统 · 学生端</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <a href="${ctx}/student/practice/list">在线练习</a>
    <a href="${ctx}/student/wrong/list">错题本</a>
    <a href="${ctx}/student/stat/list">学习统计</a>
    <a href="${ctx}/student/plan/list">学习计划</a>
    <a href="${ctx}/logout">退出登录</a>
</div>

<%-- 首页数据由 StudentHomeService 组装成 Map（request 属性 home），本页只负责取值展示 --%>
<h3>你好，${sessionScope.loginUser.realName}</h3>

<div class="cards">
    <div class="card">今日待完成计划<b>${home.todayTodoCount}</b></div>
    <div class="card">最近一次练习正确率
        <b>
            <c:choose>
                <c:when test="${empty home.lastPractice}">—</c:when>
                <c:otherwise>${home.lastPractice.correctRate}%</c:otherwise>
            </c:choose>
        </b>
    </div>
    <div class="card">薄弱知识点 Top1
        <b class="small">
            <c:choose>
                <c:when test="${empty home.weakTop1}">暂无</c:when>
                <c:otherwise>${home.weakTop1.kpName}</c:otherwise>
            </c:choose>
        </b>
    </div>
</div>

<%-- 今日待办明细：标题 + 状态，已完成的加删除线 --%>
<div class="box">
    <h4>今日待办</h4>
    <c:choose>
        <c:when test="${empty home.todayTasks}">
            <p class="tip">今天还没有安排学习任务，去 <a href="${ctx}/student/plan/add">添加一条计划</a> 吧。</p>
        </c:when>
        <c:otherwise>
            <ul>
                <c:forEach var="task" items="${home.todayTasks}">
                    <li>
                        <span class="${task.status == 1 ? 'done' : ''}">${task.taskTitle}</span>
                        （${task.status == 1 ? '已完成' : '未完成'}）
                    </li>
                </c:forEach>
            </ul>
        </c:otherwise>
    </c:choose>
    <p><a href="${ctx}/student/plan/list">管理我的学习计划 →</a></p>
</div>

<%-- 最近一次练习成绩：约定为"最近一个答题日"的正确率 --%>
<div class="box">
    <h4>最近一次练习</h4>
    <c:choose>
        <c:when test="${empty home.lastPractice}">
            <p class="tip">还没有练习记录，先去 <a href="${ctx}/student/practice/list">在线练习</a>。</p>
        </c:when>
        <c:otherwise>
            <p>${home.lastPractice.day}：答对 ${home.lastPractice.correctCount} / ${home.lastPractice.totalCount} 题，
                正确率 <strong>${home.lastPractice.correctRate}%</strong></p>
        </c:otherwise>
    </c:choose>
</div>

<%-- 薄弱知识点 Top1：复用阶段 6 的规则推荐，点击可直接进入该知识点练习 --%>
<div class="box weak">
    <h4>建议优先复习</h4>
    <c:choose>
        <c:when test="${empty home.weakTop1}">
            <p class="tip">暂无符合薄弱规则（正确率 &lt; 60% 且答题数 ≥ 3）的知识点。</p>
        </c:when>
        <c:otherwise>
            <p><strong>${home.weakTop1.kpName}</strong>（${home.weakTop1.courseName}）
                —— 正确率 ${home.weakTop1.correctRate}%，已答 ${home.weakTop1.totalCount} 次</p>
            <p><a href="${ctx}/student/practice/start?kpId=${home.weakTop1.kpId}">立即去练习 →</a></p>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>

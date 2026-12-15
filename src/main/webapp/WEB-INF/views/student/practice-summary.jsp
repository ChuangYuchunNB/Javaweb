<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>在线练习 - 本轮成绩</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .score { font-size: 22px; font-weight: bold; margin: 12px 0; }
        .bar { height: 12px; background: #eee; width: 360px; margin: 10px 0 18px; }
        .bar span { display: block; height: 12px; background: #4a90d9; }
        .tip { color: #888; }
    </style>
</head>
<body>

<%-- 统一菜单：首页 / 在线练习 / 退出登录 --%>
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

<h3>本轮练习结束</h3>

<c:if test="${not empty currentKp}">
    <p>知识点：<strong>${currentKp.kpName}</strong></p>
</c:if>

<div class="score">答对 ${correct} / ${total} 题，正确率 ${rate}%</div>
<%-- 正确率用纯 CSS 进度条呈现，不引入任何图表库 --%>
<div class="bar"><span style="width:${rate}%;"></span></div>

<p class="tip">
    本轮共 ${total} 题，已作答 ${answered} 题
    <c:if test="${answered < total}">（本轮中途结束，正确率仍按总题数计算）</c:if>
</p>

<p>
    <a href="${ctx}/student/practice/list">再选一个知识点练习</a>
    ｜ <a href="${ctx}/student/home">返回学生首页</a>
</p>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>在线练习 - 本题结果</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .ok { color: #080; font-size: 18px; font-weight: bold; margin: 12px 0; }
        .err { color: #c00; font-size: 18px; font-weight: bold; margin: 12px 0; }
        .stem { background: #f7f9fc; border-left: 3px solid #4a90d9; padding: 10px; margin: 12px 0; line-height: 1.7; }
        .row { margin: 6px 0; }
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

<p class="tip">第 ${seq} 题已提交 ｜ 本轮共 ${total} 题</p>

<%-- 判题结果由 Service 给出，这里只负责展示 --%>
<c:choose>
    <c:when test="${result.correct}">
        <div class="ok">✓ 回答正确</div>
    </c:when>
    <c:otherwise>
        <div class="err">✗ 回答错误</div>
    </c:otherwise>
</c:choose>

<div class="stem">${result.question.stem}</div>

<div class="row">你的答案：
    <strong><c:out value="${empty result.userAnswer ? '（未作答）' : result.userAnswer}"/></strong>
</div>
<div class="row">正确答案：<strong>${result.correctAnswer}</strong></div>
<div class="row">解析：
    <c:out value="${empty result.analysis ? '暂无解析' : result.analysis}"/>
</div>

<p style="margin-top: 18px;">
    <c:choose>
        <c:when test="${finished}">
            <a href="${ctx}/student/practice/summary">查看本轮成绩 →</a>
        </c:when>
        <c:otherwise>
            <a href="${ctx}/student/practice/do">下一题 →</a>
        </c:otherwise>
    </c:choose>
    ｜ <a href="${ctx}/student/practice/quit">结束本轮</a>
</p>

</body>
</html>

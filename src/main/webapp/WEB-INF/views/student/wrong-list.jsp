<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>错题本</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .cnt { color: #c00; font-weight: bold; }
        .tip { color: #888; }
        .empty { background: #f0f8ec; border: 1px solid #b7dfb0; padding: 14px; color: #080; }
        .err { color: #c00; margin: 8px 0; }
    </style>
</head>
<body>

<%-- 学生端统一菜单 --%>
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

<h3>错题本</h3>
<c:if test="${param.error == 'notFound'}"><div class="err">该题目不存在或已下架，无法重练。</div></c:if>
<p class="tip">同一道题只出现一次；「错误次数」是该题累计答错的次数。点「重练本题」可立即再做一遍。</p>

<c:choose>
    <c:when test="${empty wrongList}">
        <div class="empty">太棒了，你还没有错题。去「在线练习」刷几道题吧！</div>
    </c:when>
    <c:otherwise>
        <table>
            <tr>
                <th style="width:38%;">题干</th>
                <th>课程 / 知识点</th>
                <th>题型</th>
                <th>难度</th>
                <th>错误次数</th>
                <th>最近答错时间</th>
                <th>操作</th>
            </tr>
            <c:forEach var="row" items="${wrongList}">
                <tr>
                    <td><c:out value="${fn:substring(row.stem, 0, 50)}"/>${fn:length(row.stem) > 50 ? '…' : ''}</td>
                    <td>${row.courseName} / ${row.kpName}</td>
                    <td>
                        <c:choose>
                            <c:when test="${row.questionType == 2}">多选</c:when>
                            <c:when test="${row.questionType == 3}">判断</c:when>
                            <c:when test="${row.questionType == 4}">简答</c:when>
                            <c:otherwise>单选</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <c:choose>
                            <c:when test="${row.difficulty == 1}">简单</c:when>
                            <c:when test="${row.difficulty == 2}">较易</c:when>
                            <c:when test="${row.difficulty == 3}">中等</c:when>
                            <c:when test="${row.difficulty == 4}">较难</c:when>
                            <c:otherwise>困难</c:otherwise>
                        </c:choose>
                    </td>
                    <td><span class="cnt">${row.wrongCount}</span></td>
                    <td>${row.lastWrongTime}</td>
                    <td>
                        <a href="${ctx}/student/practice/start?questionId=${row.questionId}">重练本题</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

</body>
</html>

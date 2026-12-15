<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>学习统计</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; margin-bottom: 20px; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .cards { margin: 12px 0 20px; }
        .card { display: inline-block; border: 1px solid #ddd; border-radius: 4px; padding: 12px 22px; margin-right: 12px; text-align: center; }
        .card b { display: block; font-size: 24px; margin-top: 4px; }
        .weak { background: #fff8e1; border: 1px solid #f0ad4e; padding: 12px 16px; margin-bottom: 20px; }
        .weak h4 { color: #b25b00; margin: 0 0 8px; }
        .weak li { margin: 6px 0; }
        .bar { height: 10px; background: #eee; width: 200px; }
        .bar span { display: block; height: 10px; background: #4a90d9; }
        .bar.low span { background: #d9534f; }
        .tip { color: #888; }
        .ok { color: #080; }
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

<h3>学习统计</h3>

<%-- 1. 总览：三个数字卡片，全部由 SQL 聚合得出 --%>
<div class="cards">
    <div class="card">总答题数<b>${overview.totalCount}</b></div>
    <div class="card">答对题数<b>${overview.correctCount}</b></div>
    <div class="card">正确率<b>${overview.correctRate}%</b></div>
</div>

<%-- 2. 薄弱知识点推荐（规则版"智能"）。
     规则文案与 StudyStatServiceImpl 中的常量 WEAK_RATE_THRESHOLD / WEAK_MIN_TOTAL 对应，调整常量时请同步这里。 --%>
<div class="weak">
    <h4>建议优先复习的知识点</h4>
    <p class="tip">判定规则：某知识点正确率 &lt; 60% 且答题数 ≥ 3 次（纯规则实现，不依赖任何外部 AI）。</p>
    <c:choose>
        <c:when test="${empty weakList}">
            <p class="ok">暂时没有符合薄弱条件的知识点，继续保持！</p>
        </c:when>
        <c:otherwise>
            <ul>
                <c:forEach var="row" items="${weakList}">
                    <li>
                        <strong>${row.kpName}</strong>（${row.courseName}）
                        —— 正确率 <strong>${row.correctRate}%</strong>，已答 ${row.totalCount} 次
                        ｜ <a href="${ctx}/student/practice/start?kpId=${row.kpId}">去练习</a>
                    </li>
                </c:forEach>
            </ul>
        </c:otherwise>
    </c:choose>
</div>

<%-- 3. 按知识点分组的正确率排行：正确率低的在前；低于 60% 的进度条标红 --%>
<h4>各知识点正确率排行</h4>
<c:choose>
    <c:when test="${empty kpStats}">
        <p class="tip">还没有答题记录，先去「在线练习」做几道题。</p>
    </c:when>
    <c:otherwise>
        <table>
            <tr><th>知识点</th><th>所属课程</th><th>答题数</th><th>答对数</th><th>正确率</th><th>可视化</th></tr>
            <c:forEach var="row" items="${kpStats}">
                <tr>
                    <td>${row.kpName}</td>
                    <td>${row.courseName}</td>
                    <td>${row.totalCount}</td>
                    <td>${row.correctCount}</td>
                    <td>${row.correctRate}%</td>
                    <td>
                        <div class="bar ${row.correctRate < 60 ? 'low' : ''}">
                            <span style="width:${row.correctRate}%;"></span>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:otherwise>
</c:choose>

<%-- 4. 近 7 天每日答题量：Service 已补零，固定 7 行；条形宽度按 7 天最大值归一化 --%>
<h4>近 7 天每日答题量</h4>
<table>
    <tr><th>日期</th><th>答题数</th><th>答对数</th><th>可视化</th></tr>
    <c:forEach var="row" items="${dailyStats}">
        <tr>
            <td>${row.day}</td>
            <td>${row.totalCount}</td>
            <td>${row.correctCount}</td>
            <td><div class="bar"><span style="width:${row.percent}%;"></span></div></td>
        </tr>
    </c:forEach>
</table>

</body>
</html>

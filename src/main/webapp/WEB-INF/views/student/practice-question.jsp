<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>在线练习 - 答题中</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .meta { color: #666; margin-bottom: 10px; }
        .stem { font-size: 16px; margin: 12px 0; line-height: 1.7; }
        .opt { display: block; margin: 6px 0; }
        .bar { height: 8px; background: #eee; width: 320px; margin: 8px 0 16px; }
        .bar span { display: block; height: 8px; background: #4a90d9; }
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

<div class="meta">
    第 ${seq} / ${total} 题
    <c:if test="${not empty currentKp}">｜ 知识点：${currentKp.kpName}</c:if>
    ｜ 题型：
    <c:choose>
        <c:when test="${question.questionType == 2}">多选</c:when>
        <c:when test="${question.questionType == 3}">判断</c:when>
        <c:when test="${question.questionType == 4}">简答</c:when>
        <c:otherwise>单选</c:otherwise>
    </c:choose>
    ｜ 难度：
    <c:choose>
        <c:when test="${question.difficulty == 1}">简单</c:when>
        <c:when test="${question.difficulty == 2}">较易</c:when>
        <c:when test="${question.difficulty == 3}">中等</c:when>
        <c:when test="${question.difficulty == 4}">较难</c:when>
        <c:otherwise>困难</c:otherwise>
    </c:choose>
</div>

<%-- 进度条：纯 CSS，宽度按"已答题数 / 总题数"计算 --%>
<div class="bar"><span style="width:${(seq - 1) * 100 / total}%;"></span></div>

<form method="post" action="${ctx}/student/practice/submit">
    <div class="stem">${question.stem}</div>

    <%-- 三种作答控件：有选项的走单选/多选，无选项的走填空（简答题） --%>
    <c:choose>
        <c:when test="${empty optionList}">
            <p class="tip">本题没有选项，请直接填写答案（与标准答案一致即判对）。</p>
            <textarea name="answer" rows="3" cols="60" required></textarea>
        </c:when>
        <c:when test="${question.questionType == 2}">
            <p class="tip">多选题：可勾选多个选项。</p>
            <c:forEach var="opt" items="${optionList}">
                <label class="opt">
                    <input type="checkbox" name="answer" value="${opt.optionLabel}">
                    ${opt.optionLabel}. ${opt.optionContent}
                </label>
            </c:forEach>
        </c:when>
        <c:otherwise>
            <c:forEach var="opt" items="${optionList}">
                <label class="opt">
                    <input type="radio" name="answer" value="${opt.optionLabel}" required>
                    ${opt.optionLabel}. ${opt.optionContent}
                </label>
            </c:forEach>
        </c:otherwise>
    </c:choose>

    <p>
        <button type="submit">提交本题</button>
        ｜ <a href="${ctx}/student/practice/quit" onclick="return confirm('确定放弃本轮练习吗？已答题目已经记录，但本轮成绩不再统计。');">放弃本轮</a>
    </p>
</form>

</body>
</html>

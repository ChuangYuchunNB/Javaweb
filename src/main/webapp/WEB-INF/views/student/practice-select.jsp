<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>在线练习 - 选择知识点</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; margin-bottom: 18px; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .ok { color: #080; margin: 8px 0; }
        .err { color: #c00; margin: 8px 0; }
        .inline { display: inline; margin: 0; }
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

<c:if test="${param.msg == 'quit'}"><div class="ok">已放弃本轮练习。</div></c:if>
<c:if test="${param.error == 'noQuestion'}">
    <div class="err">该知识点下没有可练习的题目（若选了难度，可能是该难度下没有题），请换个知识点或难度。</div>
</c:if>
<c:if test="${param.error == 'noSession'}"><div class="err">本轮练习已结束或已失效，请重新选择知识点。</div></c:if>

<h3>在线练习 · 选择知识点</h3>
<p class="tip">先选课程下的一个知识点，再从「全部难度」或某一档难度进入练习；题目按顺序出，交一题判一题。</p>

<%-- 按课程分组渲染知识点：courseKpMap 是 LinkedHashMap&lt;Course, List&lt;KnowledgePoint&gt;&gt; --%>
<c:forEach var="entry" items="${courseKpMap}">
    <h4>${entry.key.courseName}（${entry.key.courseCode}）</h4>
    <c:choose>
        <c:when test="${empty entry.value}">
            <p class="tip">该课程下暂无启用的知识点。</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th style="width:40%;">知识点</th>
                    <th style="width:15%;">难度</th>
                    <th>开始练习</th>
                </tr>
                <c:forEach var="kp" items="${entry.value}">
                    <tr>
                        <td>${kp.kpName}</td>
                        <td>
                            <c:choose>
                                <c:when test="${kp.difficulty == 1}">简单</c:when>
                                <c:when test="${kp.difficulty == 2}">较易</c:when>
                                <c:when test="${kp.difficulty == 3}">中等</c:when>
                                <c:when test="${kp.difficulty == 4}">较难</c:when>
                                <c:otherwise>困难</c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <%-- 用 GET 表单把 kpId + difficulty 一起带过去，不写 JS --%>
                            <form class="inline" method="get" action="${ctx}/student/practice/start">
                                <input type="hidden" name="kpId" value="${kp.id}">
                                <select name="difficulty">
                                    <option value="">全部难度</option>
                                    <option value="1">1 简单</option>
                                    <option value="2">2 较易</option>
                                    <option value="3">3 中等</option>
                                    <option value="4">4 较难</option>
                                    <option value="5">5 困难</option>
                                </select>
                                <button type="submit">开始练习</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</c:forEach>

<c:if test="${empty courseKpMap}">
    <p>系统里还没有课程，请联系教师在「课程管理」中新增。</p>
</c:if>

</body>
</html>

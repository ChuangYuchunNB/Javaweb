<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<html>
<head>
    <title>新增学习计划</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        .err { color: #c00; margin: 8px 0; }
        .tip { color: #888; }
        label { display: inline-block; width: 90px; vertical-align: top; }
        input[type=text], select, textarea { width: 360px; max-width: 80%; }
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

<h3>新增学习计划</h3>
<p class="tip">选择知识点和计划日期即可；标题留空时，系统会自动生成“学习「知识点名」”。</p>
<c:if test="${not empty error}"><div class="err"><c:out value="${error}"/></div></c:if>

<c:choose>
    <c:when test="${empty courseKpMap}">
        <p>暂无课程和知识点，请联系教师先维护课程内容。</p>
        <p><a href="${ctx}/student/plan/list">返回计划列表</a></p>
    </c:when>
    <c:otherwise>
        <form method="post" action="${ctx}/student/plan/add">
            <p>
                <label for="kpId">知识点 *</label>
                <select id="kpId" name="kpId" required>
                    <option value="">请选择知识点</option>
                    <c:forEach var="entry" items="${courseKpMap}">
                        <optgroup label="${entry.key.courseName}（${entry.key.courseCode}）">
                            <c:forEach var="kp" items="${entry.value}">
                                <option value="${kp.id}" ${param.kpId == kp.id ? 'selected' : ''}>${kp.kpName}</option>
                            </c:forEach>
                        </optgroup>
                    </c:forEach>
                </select>
            </p>
            <p>
                <label for="planDate">计划日期 *</label>
                <input id="planDate" type="date" name="planDate" required value="${param.planDate}">
            </p>
            <p>
                <label for="taskTitle">任务标题</label>
                <input id="taskTitle" type="text" name="taskTitle" maxlength="100"
                       value="${param.taskTitle}" placeholder="可选，最多 100 字">
            </p>
            <p>
                <label for="remark">备注</label>
                <textarea id="remark" name="remark" rows="4" maxlength="255"
                          placeholder="可选，最多 255 字"><c:out value="${param.remark}"/></textarea>
            </p>
            <p>
                <label></label>
                <button type="submit">保存计划</button>
                <a href="${ctx}/student/plan/list">返回列表</a>
            </p>
        </form>
    </c:otherwise>
</c:choose>

</body>
</html>

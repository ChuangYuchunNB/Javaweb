<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>课程管理</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .ok { color: #080; margin: 8px 0; }
        .err { color: #c00; margin: 8px 0; }
        .op a, .op button { margin-right: 6px; }
        .inline { display: inline; }
    </style>
</head>
<body>

<%-- 统一菜单：课程管理 / 知识点管理 / 退出登录 --%>
<div class="nav">
    <strong>智能学习辅助系统 · 教师端</strong>
    ｜ 当前用户：${sessionScope.loginUser.realName}（${sessionScope.loginRoleName}）
    <a href="${pageContext.request.contextPath}/teacher/home">首页</a>
    <a href="${pageContext.request.contextPath}/teacher/course/list">课程管理</a>
    <a href="${pageContext.request.contextPath}/teacher/kp/list">知识点管理</a>
    <a href="${pageContext.request.contextPath}/teacher/plan/list">学生学习计划</a>
    <a href="${pageContext.request.contextPath}/logout">退出登录</a>
</div>

<%-- 操作结果提示：用固定的提示码跳转，避免中文参数在 URL 里乱码 --%>
<c:if test="${param.msg == 'addOk'}"><div class="ok">新增成功</div></c:if>
<c:if test="${param.msg == 'editOk'}"><div class="ok">修改成功</div></c:if>
<c:if test="${param.msg == 'deleteOk'}"><div class="ok">删除成功</div></c:if>
<c:if test="${param.error == 'hasKp'}">
    <div class="err">该课程下还有知识点，不能删除。请先进入「知识点管理」清空该课程的知识点。</div>
</c:if>
<c:if test="${param.error == 'inUse'}">
    <div class="err">该课程已被其他数据引用，无法删除。</div>
</c:if>
<c:if test="${param.error == 'notFound'}"><div class="err">记录不存在或已被删除。</div></c:if>

<h3>课程管理</h3>
<p><a href="${pageContext.request.contextPath}/teacher/course/add">+ 新增课程</a></p>

<table>
    <tr>
        <th>ID</th>
        <th>课程编码</th>
        <th>课程名称</th>
        <th>课程简介</th>
        <th>状态</th>
        <th>知识点</th>
        <th>创建时间</th>
        <th>操作</th>
    </tr>
    <c:forEach var="c" items="${courseList}">
        <tr>
            <td>${c.id}</td>
            <td>${c.courseCode}</td>
            <td>${c.courseName}</td>
            <td>${c.description}</td>
            <td>${c.status == 1 ? '启用' : '停用'}</td>
            <td><a href="${pageContext.request.contextPath}/teacher/kp/list?courseId=${c.id}">查看知识点</a></td>
            <td><fmt:formatDate value="${c.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
            <td class="op">
                <a href="${pageContext.request.contextPath}/teacher/course/edit?id=${c.id}">修改</a>
                <%-- 删除走 POST：GET 删除可能被浏览器预取或误触 --%>
                <form class="inline" action="${pageContext.request.contextPath}/teacher/course/delete"
                      method="post" onsubmit="return confirm('确定删除课程「${c.courseName}」吗？');">
                    <input type="hidden" name="id" value="${c.id}">
                    <button type="submit">删除</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty courseList}">
        <tr><td colspan="8">暂无课程，请先新增。</td></tr>
    </c:if>
</table>

</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>知识点管理</title>
    <style>
        body { font-family: "Microsoft YaHei", Arial; font-size: 14px; margin: 16px; }
        .nav { border-bottom: 1px solid #ccc; padding-bottom: 8px; margin-bottom: 12px; }
        .nav a { margin-right: 12px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ccc; padding: 6px 8px; text-align: left; }
        th { background: #f2f6fa; }
        .ok { color: #080; margin: 8px 0; }
        .err { color: #c00; margin: 8px 0; }
        .inline { display: inline; }
        .picker a { display: block; margin: 4px 0; }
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

<c:if test="${param.msg == 'addOk'}"><div class="ok">新增成功</div></c:if>
<c:if test="${param.msg == 'editOk'}"><div class="ok">修改成功</div></c:if>
<c:if test="${param.msg == 'deleteOk'}"><div class="ok">删除成功</div></c:if>
<c:if test="${param.error == 'inUse'}">
    <div class="err">该知识点已被题目引用，无法删除。</div>
</c:if>
<c:if test="${param.error == 'notFound'}"><div class="err">记录不存在或已被删除。</div></c:if>

<%-- 没有选择课程时：先让老师挑一个课程 --%>
<c:choose>
    <c:when test="${empty currentCourse}">
        <h3>知识点管理</h3>
        <p>知识点从属于课程，请先选择要维护的课程：</p>
        <div class="picker">
            <c:forEach var="c" items="${courseList}">
                <a href="${pageContext.request.contextPath}/teacher/kp/list?courseId=${c.id}">
                    ${c.courseCode} — ${c.courseName}
                </a>
            </c:forEach>
            <c:if test="${empty courseList}">
                <p>还没有任何课程，请先到「课程管理」新增课程。</p>
            </c:if>
        </div>
    </c:when>

    <c:otherwise>
        <h3>知识点管理：${currentCourse.courseName}（${currentCourse.courseCode}）</h3>
        <p>
            <a href="${pageContext.request.contextPath}/teacher/kp/add?courseId=${currentCourse.id}">+ 新增知识点</a>
            ｜ <a href="${pageContext.request.contextPath}/teacher/kp/list">切换课程</a>
        </p>

        <table>
            <tr>
                <th>ID</th>
                <th>知识点名称</th>
                <th>编码</th>
                <th>难度</th>
                <th>排序</th>
                <th>状态</th>
                <th>说明</th>
                <th>创建时间</th>
                <th>操作</th>
            </tr>
            <c:forEach var="kp" items="${kpList}">
                <tr>
                    <td>${kp.id}</td>
                    <td>${kp.kpName}</td>
                    <td>${kp.kpCode}</td>
                    <td>
                        <c:choose>
                            <c:when test="${kp.difficulty == 1}">简单</c:when>
                            <c:when test="${kp.difficulty == 2}">较易</c:when>
                            <c:when test="${kp.difficulty == 3}">中等</c:when>
                            <c:when test="${kp.difficulty == 4}">较难</c:when>
                            <c:otherwise>困难</c:otherwise>
                        </c:choose>
                    </td>
                    <td>${kp.sortNo}</td>
                    <td>${kp.status == 1 ? '启用' : '停用'}</td>
                    <td>${kp.description}</td>
                    <td><fmt:formatDate value="${kp.createTime}" pattern="yyyy-MM-dd HH:mm"/></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/teacher/kp/edit?id=${kp.id}">修改</a>
                        <form class="inline" action="${pageContext.request.contextPath}/teacher/kp/delete"
                              method="post" onsubmit="return confirm('确定删除知识点「${kp.kpName}」吗？');">
                            <input type="hidden" name="id" value="${kp.id}">
                            <button type="submit">删除</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty kpList}">
                <tr><td colspan="9">该课程还没有知识点，请点击上方「新增知识点」。</td></tr>
            </c:if>
        </table>
    </c:otherwise>
</c:choose>

</body>
</html>

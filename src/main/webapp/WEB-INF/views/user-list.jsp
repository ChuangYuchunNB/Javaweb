<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>用户列表</title>
</head>
<body>
<h2>用户列表（当前登录：${loginUser.realName}）</h2>

<p>
    <a href="${pageContext.request.contextPath}/user/add">＋ 新增用户</a>
    &nbsp;|&nbsp;
    <a href="${pageContext.request.contextPath}/logout">退出登录</a>
</p>

<table border="1" cellspacing="0" cellpadding="6">
    <tr>
        <th>ID</th>
        <th>用户名</th>
        <th>密码</th>
        <th>真实姓名</th>
        <th>性别</th>
        <th>手机号</th>
        <th>邮箱</th>
        <th>状态</th>
        <th>创建时间</th>
        <th>操作</th>
    </tr>
    <c:forEach var="u" items="${userList}">
        <tr>
            <td>${u.id}</td>
            <td>${u.username}</td>
            <td>${u.password}</td>
            <td>${u.realName}</td>
            <td>${u.gender == 1 ? '男' : (u.gender == 2 ? '女' : '未知')}</td>
            <td>${u.phone}</td>
            <td>${u.email}</td>
            <td>${u.status == 1 ? '启用' : '停用'}</td>
            <td><fmt:formatDate value="${u.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
            <td>
                <a href="${pageContext.request.contextPath}/user/edit?id=${u.id}">修改</a>
                <a href="${pageContext.request.contextPath}/user/delete?id=${u.id}"
                   onclick="return confirm('确定删除该用户吗？');">删除</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
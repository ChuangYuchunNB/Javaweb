<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>修改用户</title>
</head>
<body>
<h2>修改用户</h2>

<form action="${pageContext.request.contextPath}/user/edit" method="post">
    <%-- 隐藏域携带主键 --%>
    <input type="hidden" name="id" value="${user.id}">

    <p>用户名　：<input type="text" name="username" value="${user.username}"></p>
    <p>密　码　：<input type="text" name="password" value="${user.password}"></p>
    <p>真实姓名：<input type="text" name="realName" value="${user.realName}"></p>
    <p>性　别　：
        <select name="gender">
            <option value="0" ${user.gender == 0 ? 'selected' : ''}>未知</option>
            <option value="1" ${user.gender == 1 ? 'selected' : ''}>男</option>
            <option value="2" ${user.gender == 2 ? 'selected' : ''}>女</option>
        </select>
    </p>
    <p>手机号　：<input type="text" name="phone" value="${user.phone}"></p>
    <p>邮　箱　：<input type="text" name="email" value="${user.email}"></p>
    <p>状　态　：
        <select name="status">
            <option value="1" ${user.status == 1 ? 'selected' : ''}>启用</option>
            <option value="0" ${user.status == 0 ? 'selected' : ''}>停用</option>
        </select>
    </p>
    <p>
        <button type="submit">保 存</button>
        <a href="${pageContext.request.contextPath}/user/list">返回列表</a>
    </p>
</form>
</body>
</html>
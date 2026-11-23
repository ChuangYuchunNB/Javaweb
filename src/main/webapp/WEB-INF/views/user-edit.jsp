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
    <p>
        <button type="submit">保 存</button>
        <a href="${pageContext.request.contextPath}/user/list">返回列表</a>
    </p>
</form>
</body>
</html>
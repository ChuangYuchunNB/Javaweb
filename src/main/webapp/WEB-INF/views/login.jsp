<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>用户登录</title>
</head>
<body>
<h2>用户登录</h2>

<%-- 登录失败时显示错误提示 --%>
<p style="color: red;">${error}</p>

<form action="${pageContext.request.contextPath}/login" method="post">
    <p>用户名：<input type="text" name="username" value="admin"></p>
    <p>密　码：<input type="password" name="password" value="123456"></p>
    <p><button type="submit">登 录</button></p>
</form>
</body>
</html>
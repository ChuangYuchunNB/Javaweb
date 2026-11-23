<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>新增用户</title>
</head>
<body>
<h2>新增用户</h2>

<form action="${pageContext.request.contextPath}/user/add" method="post">
    <p>用户名　：<input type="text" name="username"></p>
    <p>密　码　：<input type="text" name="password"></p>
    <p>真实姓名：<input type="text" name="realName"></p>
    <p>
        <button type="submit">保 存</button>
        <a href="${pageContext.request.contextPath}/user/list">返回列表</a>
    </p>
</form>
</body>
</html>
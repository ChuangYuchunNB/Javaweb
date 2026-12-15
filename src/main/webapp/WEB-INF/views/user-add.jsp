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
    <p>性　别　：
        <select name="gender">
            <option value="0" selected>未知</option>
            <option value="1">男</option>
            <option value="2">女</option>
        </select>
    </p>
    <p>手机号　：<input type="text" name="phone"></p>
    <p>邮　箱　：<input type="text" name="email"></p>
    <p>
        <button type="submit">保 存</button>
        <a href="${pageContext.request.contextPath}/user/list">返回列表</a>
    </p>
</form>
</body>
</html>
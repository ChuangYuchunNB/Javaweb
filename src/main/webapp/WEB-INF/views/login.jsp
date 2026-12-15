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
    <p>用户名：<input type="text" name="username" value="admin" required></p>
    <p>密　码：<input type="password" name="password" value="123456" required></p>
    <p><button type="submit">登 录</button></p>
</form>

<hr>
<%-- 演示账号提示：密码都是 123456，均来自初始化种子数据 --%>
<p style="color: #666; font-size: 13px;">
    演示账号：<br>
    admin / 123456（管理员，进入 /admin/home）<br>
    teacher / 123456（教师，进入 /teacher/home）<br>
    student / 123456（学生，进入 /student/home）
</p>
</body>
</html>

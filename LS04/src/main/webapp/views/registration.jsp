<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Form đăng ký</title>
</head>
<body>
<h2>Form Đăng Ký</h2>

<form action="${pageContext.request.contextPath}/register" method="post">
    <label>Tên người dùng:</label><br>
    <input type="text" name="userName" value="${user.userName}" /><br>
    <span style="color:red">${nameError}</span><br><br>

    <label>Email:</label><br>
    <input type="email" name="email" value="${user.email}" /><br>
    <span style="color:red">${emailError}</span><br><br>

    <label>Số điện thoại:</label><br>
    <input type="tel" name="phoneNumber" value="${user.phoneNumber}" /><br>
    <span style="color:red">${phoneError}</span><br><br>

    <input type="submit" value="Đăng ký" />
</form>
</body>
</html>

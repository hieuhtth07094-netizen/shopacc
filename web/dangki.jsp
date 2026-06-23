<%-- 
    Document   : dangki
    Created on : Jun 22, 2026, 10:28:51 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Đăng kí tài khoản</h1>
        <p style="color: green">${message}</p>
        <p style="color: red">${messages}</p>
        <form action="${pageContext.request.contextPath}/dangki" method="post">

            Username:<input type="text" name="username" required><br><br>
            Password:<input type="password" name="password" required><br><br>
            email:<input type="text" name="email" required><br><br>
            Role:
            <select name="role">
                <option value="1">Admin</option>
                <option value="2">Nhân viên</option>
                <option value="3">Khách hàng</option>
            </select>
            
            <br><br>

            <input type="submit" value="Đăng kí">
            <input type="button" value="Đăng nhập"
       onclick="window.location.href='login.jsp'">
            
        </form>
    </body>
</html>

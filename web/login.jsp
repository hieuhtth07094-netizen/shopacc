<%-- 
    Document   : login
    Created on : Jun 22, 2026, 9:42:34 PM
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
        <h1>đăng nhập</h1>

        <p style="color:red">${error}</p>

        <form action="${pageContext.request.contextPath}/login" method="post">
            username:<input type ="text" name = "username" required> <br> <br>
            password:<input type ="text" name = "password" required> <br> <br>
            <input type="submit" value = "Đăng nhập ">
            <input type="button" value="Đăng kí"
                   onclick="window.location.href = 'dangki.jsp'">
            <input type="button" value=" Quên mật khẩu?"
                   onclick="window.location.href = 'quenmatkhau.jsp'">
        </form>

    </body>
</html>

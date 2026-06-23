<%-- 
    Document   : quenmatkhau
    Created on : Jun 23, 2026, 8:18:47 AM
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
        <form action="forgotPassword" method="post">

            <h2>Quên mật khẩu</h2>

            Gmail:

            <input type="email" name="email" required>

            <button type="submit">
                Gửi OTP
            </button>

            <p style="color:red">
                ${error}
            </p>

        </form>
    </body>
</html>

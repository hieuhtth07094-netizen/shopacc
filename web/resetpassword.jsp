<%-- 
    Document   : resetpassword
    Created on : Jun 23, 2026, 8:23:01 AM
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
        <form action="resetPassword" method="post">

            <h2>Mật khẩu mới</h2>

            <input type="password"
                   name="password"
                   required>

            <button type="submit">
                Đổi mật khẩu
            </button>

        </form>
    </body>
</html>

<%-- 
    Document   : verifyotp
    Created on : Jun 23, 2026, 8:21:57 AM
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

        <form action="verifyOTP" method="post">

            <h2>Nhập OTP</h2>

            <input type="text"
                   name="otp"
                   required>

            <button type="submit">
                Xác nhận
            </button>

            <p style="color:red">
                ${error}
            </p>

        </form>
    </body>
</html>

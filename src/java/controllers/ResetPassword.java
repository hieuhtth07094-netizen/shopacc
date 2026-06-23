package controllers;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import sevices.nguoidungSevices;

@WebServlet("/resetPassword")
public class ResetPassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String password=
                request.getParameter(
                        "password");

        HttpSession session=
                request.getSession();

        String email=
                (String)session.getAttribute(
                        "emailReset");

        boolean check=
                nguoidungSevices
                        .updatePassword(
                                email,
                                password);

        session.removeAttribute("otp");
        session.removeAttribute("otpExpire");
        session.removeAttribute("emailReset");

        if(check){

            request.setAttribute(
                    "message",
                    "Đổi mật khẩu thành công");

            request.getRequestDispatcher(
                    "login.jsp")
                    .forward(request,response);

        }else{

            response.getWriter()
                    .println("Lỗi cập nhật");
        }
    }
}
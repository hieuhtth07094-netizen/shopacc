package controllers;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/verifyOTP")
public class VerifyOTP extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String userOTP=
                request.getParameter("otp");

        HttpSession session=
                request.getSession();

        String otp=
                (String)session.getAttribute("otp");

        Long expire=
                (Long)session.getAttribute(
                        "otpExpire");

        if(expire==null ||
           System.currentTimeMillis()>expire){

            request.setAttribute(
                    "error",
                    "OTP hết hạn");

            request.getRequestDispatcher(
                    "verifyotp.jsp")
                    .forward(request,response);

            return;
        }

        if(userOTP.equals(otp)){

            response.sendRedirect(
                    "resetpassword.jsp");

        }else{

            request.setAttribute(
                    "error",
                    "OTP không đúng");

            request.getRequestDispatcher(
                    "verifyotp.jsp")
                    .forward(request,response);
        }
    }
}
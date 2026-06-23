package controllers;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Random;
import java.util.Properties;

import models.nguoidung;
import sevices.nguoidungSevices;

import jakarta.mail.*;
import jakarta.mail.internet.*;

@WebServlet("/forgotPassword")
public class ForgotPassword extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");

        nguoidung user = nguoidungSevices.findByEmail(email);

        if (user == null) {
            request.setAttribute("error", "Email không tồn tại");
            request.getRequestDispatcher("quenmatkhau.jsp")
                   .forward(request, response);
            return;
        }

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000)
        );

        HttpSession session = request.getSession();
        session.setAttribute("otp", otp);
        session.setAttribute("emailReset", email);
        session.setAttribute("otpExpire",
                System.currentTimeMillis() + 5 * 60 * 1000);

        System.out.println("OTP = " + otp);

        // SMTP CONFIG
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        // EMAIL TÀI KHOẢN GỬI
        String senderEmail = "hieuhtth07094@gmail.com";
        String appPassword = "lvhh vhlg esip dhyr";

        Session mailSession = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, appPassword);
            }
        });

        try {
            Message message = new MimeMessage(mailSession);

            message.setFrom(new InternetAddress(senderEmail)); // PHẢI TRÙNG ACCOUNT GỬI

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(email)
            );

            message.setSubject("OTP Reset Password");
            message.setText("Mã OTP của bạn là: " + otp);

            Transport.send(message);

            System.out.println("MAIL SENT OK");

        } catch (MessagingException e) {
            e.printStackTrace();
            throw new RuntimeException("Gửi mail thất bại: " + e.getMessage());
        }

        response.sendRedirect("verifyotp.jsp");
    }
}
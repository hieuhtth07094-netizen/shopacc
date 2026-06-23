/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controllers;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import sevices.nguoidungSevices;

/**
 *
 * @author Admin
 */
@WebServlet(name = "login", urlPatterns = {"/login"})
public class login extends HttpServlet {

  

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         request.getRequestDispatcher("login.jsp").forward(request, response);
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
             String username = request.getParameter("username");
        String password = request.getParameter("password");
        var account = nguoidungSevices.login(username, password); // Thử lấy 1 account phù hợp
        if (account!=null) { // Không tồn tại => đẩy thông báo về lại form
            HttpSession session = request.getSession(); // Tạo ra cái để lưu thông tin
            session.setAttribute("acc", account);
            int role = account.getRole();
            if (role == 1) {
                response.sendRedirect("admin.jsp");
            } else if (role == 2) {
                response.sendRedirect("nhanvien.jsp");
            } else if (role == 3) {
                response.sendRedirect("nguoidung.jsp");
            }
        }else {
            request.setAttribute("error", "Sai thông tin đăng nhập");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

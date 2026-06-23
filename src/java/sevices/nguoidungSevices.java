/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sevices;

import models.nguoidung;
import java.sql.*;

/**
 *
 * @author Admin
 */
public class nguoidungSevices {

    private static Connection getConnection() throws Exception {
        // Them encrypt=true;trustServerCertificate=true de chong loi SSL tren SQL Server doi moi
        String url = "jdbc:sqlserver://localhost:1433;databaseName=SHOPACC;encrypt=true;trustServerCertificate=true";
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, "sa", "123456789");

    }

    public static nguoidung login(String username, String password) {
        String query = "SELECT * FROM NguoiDung WHERE Name = ? AND  Password = ?";
        // Dung try-with-resources de tu dong dong ket noi, code sach hon
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new nguoidung(rs.getString("Name"), rs.getString("Password"), rs.getString("Email"), rs.getInt("Role"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean register(nguoidung user) {
        String query = "INSERT INTO NguoiDung VALUES (?, ?, ?, ?,0,'','')";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setInt(4, user.getRole());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;

    }

    public static nguoidung findByEmail(String email) {
        String query = "SELECT * FROM NguoiDung WHERE Email = ?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new nguoidung(
                        rs.getString("Name"),
                        rs.getString("Password"),
                        rs.getString("Email"),
                        rs.getInt("Role"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static boolean updatePassword(String email, String password) {

        String query
                = "UPDATE NguoiDung SET Password=? WHERE Email=?";

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, password);
            ps.setString(2, email);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}

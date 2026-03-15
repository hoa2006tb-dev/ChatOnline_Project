package com.chat.main;
import java.sql.*;

public class DBConnection {
   public static Connection getConnection() {
        try {
         // Bước này để nạp Driver vào hệ thống
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Chuỗi kết nối: Bạn kiểm tra kỹ tên DatabaseName=ChatDB nhé
     String url = "jdbc:sqlserver://localhost:1433;databaseName=ChatDB;encrypt=true;trustServerCertificate=true;";
            String user = "sa";
            String pass = "123456"; // Đảm bảo mật khẩu SQL của bạn đúng là thế này
            
            return DriverManager.getConnection(url, user, pass);
       } catch (ClassNotFoundException e) {
            System.err.println("Chưa thêm thư viện JDBC vào Libraries!");
            return null;
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối CSDL (Sai pass hoặc chưa bật TCP/IP): " + e.getMessage());
            return null;
        }
    }
}

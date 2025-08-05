package com.vcube.DBconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBconnection {

    public static boolean validateUser(String username, String password) throws ClassNotFoundException, SQLException {
        boolean status = false;

        // Load JDBC driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("✅ JDBC Driver loaded successfully");

        // Connect to your MySQL database (batch23)
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/batch23", "root", "root"
        );
        System.out.println("✅ Database connected successfully!");

        // Query to validate user from 'Logininfo' table (if that's your table name)
        String query = "SELECT * FROM login WHERE username = ? AND password = ?";
        PreparedStatement psmt = con.prepareStatement(query);
        psmt.setString(1, username);
        psmt.setString(2, password);

        ResultSet rs = psmt.executeQuery();
        if (rs.next()) {
            status = true;
        }

        // Clean up
        rs.close();
        psmt.close();
        con.close();

        return status;
    }
}

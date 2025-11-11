package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class demo {
    static final String url = "jdbc:mysql://localhost:3306"; 
    static final String user = "root";
    static final String pass = "gupta321@";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            Statement stat = conn.createStatement();

            String sql = "CREATE DATABASE IF NOT EXISTS ABC";
            stat.executeUpdate(sql);
            System.out.println("Database is Successfully created ");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

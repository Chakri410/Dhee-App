package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection connection;

    public static Connection getConnection() {

        try {

            if (connection == null || connection.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/dhee_academy",
                        "root",
                        "tiger");   // Change password if yours is different
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}
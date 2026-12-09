package com.delivery.food.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionUtil {
    private static final String URL =
            "jdbc:mysql://localhost:3306/my_food_delivery";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "MdEjaz@123";

    public static Connection createConnection() throws SQLException {
        Connection con = DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
        return con;
    }
}

package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Author  : Pawan Kumar
 * Date    : 29-11-2026
 * Time    : 11:43
 * Project : FoodDeliveryJDBC
 *
 */
public class DBConnection {

    private static final String URL="jdbc:mysql://localhost:3306/food_delivery_app";
    private static final String USER="root";
    private static final String PASSWORD="Pawan@123";

    public static Connection getConnection() throws SQLException {
        return  DriverManager.getConnection(URL,USER,PASSWORD);
    };


}

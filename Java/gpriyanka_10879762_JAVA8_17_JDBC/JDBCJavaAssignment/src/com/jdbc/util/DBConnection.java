package com.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/fooddeliverydB";
	private static final String USER = "root";
	private static final String PASSWORD = "Kalyani@252917";

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}

	public static String testConnection() throws SQLException {
		try (Connection connection = getConnection()) {
			return connection.getMetaData().getDatabaseProductName();
		}
	}
}

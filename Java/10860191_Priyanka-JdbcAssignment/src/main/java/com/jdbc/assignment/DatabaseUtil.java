package com.jdbc.assignment;

import java.sql.Connection;
import java.sql.DriverManager;
public class DatabaseUtil {

		public static Connection createConnection() throws Exception
	    {
	        //Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employee_database","root","root");
	        return con;
	    }
	
}

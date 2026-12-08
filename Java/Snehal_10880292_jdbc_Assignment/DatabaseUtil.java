package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
public class DatabaseUtil {

		public static Connection createConnection() throws Exception
	    {
	        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_employee_database","root","root");
	        return con;
	    }
	
}

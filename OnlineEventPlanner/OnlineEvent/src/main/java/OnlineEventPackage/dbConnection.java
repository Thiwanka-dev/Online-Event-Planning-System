package OnlineEventPackage;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbConnection {
	
	private static String url = "jdbc:mysql://localhost:3306/online_event_planners";
	private static String user = "root";
	private static String pass = "Dcvk197193";
	private static Connection con; 
	
	public static Connection getConnection(){
		
		try {
			
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection(url, user, pass);
			
		}
		catch(Exception e) {
			
			System.out.println("Data base not connected !!!");
			
		}
		return con;
	}

}

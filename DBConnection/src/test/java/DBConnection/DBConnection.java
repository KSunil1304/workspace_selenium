package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://nhdbtest.czvgsfkl9jqg.ap-south-1.rds.amazonaws.com:3306/ebdb";
		String user = "nanotest";
		String password = "nanotest123";

		try (Connection conn = DriverManager.getConnection(url, user, password)) {
			System.out.println("Connection successful!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

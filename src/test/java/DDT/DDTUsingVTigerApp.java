package DDT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DDTUsingVTigerApp {

	public static void main(String[] args) {


		// Use the old driver class name for 5.1.x connectors
		String driver = "com.mysql.cj.jdbc.Driver"; 

		// Connection URL explicitly stating port 33307 and database name
		// useSSL=false is required for older MySQL setups to avoid handshake issues
		String url = "jdbc:mysql://localhost:33307/vtigercrm540?useSSL=false&allowPublicKeyRetrieval=true&disabledAuthenticationPlugins=com.mysql.cj.protocol.a.authentication.CachingSha2PasswordPlugin";
		String username = "root";
		String password = "root";

		try {
			// Load the driver
			Class.forName(driver);
			System.out.println("Connecting to Vtiger database...");

			// Establish Connection
			Connection connection = DriverManager.getConnection(url, username, password);
			System.out.println("Connected Successfully!");

			// Test Query: Fetch a few records from the master entity table
			String query = "SELECT crmid, setype, createdtime FROM vtiger_crmentity LIMIT 5";
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(query);

			System.out.println("\n--- Sample Vtiger Records ---");
			while (resultSet.next()) {
				int id = resultSet.getInt("crmid");
				String type = resultSet.getString("setype");
				String created = resultSet.getString("createdtime");
				System.out.println("ID: " + id + " | Module: " + type + " | Created: " + created);
			}

			// Close connections
			resultSet.close();
			statement.close();
			connection.close();

		} catch (Exception e) {
			System.err.println("Database connection failed!");
			e.printStackTrace();
		}
	}

}

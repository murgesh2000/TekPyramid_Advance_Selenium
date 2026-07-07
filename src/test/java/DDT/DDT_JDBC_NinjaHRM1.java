package DDT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import net.datafaker.Faker;

public class DDT_JDBC_NinjaHRM1 {

	public static void main(String[] args) throws Exception {

		Faker fake = new Faker();

		String URL = "jdbc:mysql://127.0.0.1:3307/";
		String USN = "root";
		String PWD = "root";
		String newDBName = "MurugeshDB";

		String createQueary = "CREATE DATABASE IF NOT EXISTS " + newDBName;

		try {

			//			Driver driverRef = new Driver();
			//			DriverManager.registerDriver(driverRef);

			Connection conn = DriverManager.getConnection(URL, USN, PWD);

			Statement stat = conn.createStatement();

			System.out.println(stat.executeUpdate(createQueary));
		}catch (Exception e) {
			System.err.println("Database connection failed!");
			e.printStackTrace();
		}
	}

}

package DDT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DDTUsingSQLPlus {

	public static void main(String[] args) throws Exception {
		
		//Add ojdbc14 dependacies from mvn repositry

		String url = "jdbc:oracle:thin:@localhost:1521:XE"; 
		String username = "scott"; 
		String password = "Tiger"; // Enter the password you used in SQL*Plus
		// Goto C:\oracle\product\10.2.0\db_1\jdbc\lib -RUN below command in CMD
		//mvn install:install-file -Dfile=ojdbc14.jar -DgroupId=com.oracle -DartifactId=ojdbc14 -Dversion=10.2.0.4.0 -Dpackaging=jar -- Need this line for manually tell mvn to locate my OJDBC without looking in mvn repositry
		// Load the legacy driver class explicitly
		Class.forName("oracle.jdbc.driver.OracleDriver");

		System.out.println("Connecting to Oracle Database...");
		Connection conn = DriverManager.getConnection(url, username, password);

		Statement stat = conn.createStatement();

		ResultSet resSet = stat.executeQuery("Select * from emp");

		while (resSet.next()) {
			System.out.println(resSet.getString(1)+"\t"+resSet.getString(1)+"\t"+resSet.getString(2)+"\t"+resSet.getString(3)+"\t"+resSet.getString(4)+"\t"+resSet.getString(5)+"\t"+resSet.getString(6));
		}


	}

}



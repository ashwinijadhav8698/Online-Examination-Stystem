package examDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConfig {

	private static Connection con;

	public static Connection getConnection() {
		try {
			if (con == null || con.isClosed()) {

				Class.forName("com.mysql.cj.jdbc.Driver");

				con = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_exam_system", "root", "Ashu@#8698");
				System.out.println("Database Connected");
			}

		} catch (Exception e) 
		{
			System.out.println("DB Error: " + e);
		}
		return con;
	}
}
package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import examDB.DBConfig;

public class AdminRepositoryImpl implements AdminRepository {

	Connection con;
	PreparedStatement stmt;

	public AdminRepositoryImpl() {
		con = DBConfig.getConnection();
	}

	@Override
	public boolean isAdminLogin(String email, String password) {

		try {

			stmt = con.prepareStatement(
				"select * from admin where email=? and password=?"
			);

			stmt.setString(1, email);
			stmt.setString(2, password);

			ResultSet rs = stmt.executeQuery();

			return rs.next();

		} catch (Exception ex) {
			System.out.println(ex);
			return false;
		}
	}
}
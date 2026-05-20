package controller;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import examDB.DBConfig;

@WebServlet("/login")
public class LoginController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {

			Connection con = DBConfig.getConnection();

			String sql = "SELECT * FROM students WHERE email=? AND password=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				HttpSession session = request.getSession();

				session.setAttribute("studentId", rs.getInt("student_id"));

				session.setAttribute("studentName", rs.getString("student_name"));

				session.setAttribute("email", email);

				response.sendRedirect("studentDashboard");

			} else {
				response.getWriter().println("Login Failed");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
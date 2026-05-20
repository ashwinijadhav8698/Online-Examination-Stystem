package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import examDB.DBConfig;

@WebServlet("/updateProfile")
public class UpdateProfileController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");
		String course = request.getParameter("course");
		String id = request.getParameter("id");

		try {
			Connection con = DBConfig.getConnection();

			String sql = "UPDATE students SET student_name=?, email=?, mobile=?, course=? WHERE student_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setString(1, name);
			ps.setString(2, email);
			ps.setString(3, mobile);
			ps.setString(4, course);
			ps.setInt(5, Integer.parseInt(id));

			int i = ps.executeUpdate();

			if (i > 0) {
				response.sendRedirect("viewProfile?msg=updated");// FIXED
			} else {
				response.sendRedirect("viewProfile?msg=updated");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteStudent")
public class DeleteStudentController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		try {

			Connection con = DBConfig.getConnection();

			PreparedStatement ps1 = con.prepareStatement("delete from result where student_id=?");

			ps1.setInt(1, id);

			ps1.executeUpdate();

			PreparedStatement ps2 = con.prepareStatement("delete from student_exam where student_id=?");

			ps2.setInt(1, id);

			ps2.executeUpdate();

			PreparedStatement ps3 = con.prepareStatement("delete from students where student_id=?");

			ps3.setInt(1, id);

			int i = ps3.executeUpdate();

			if (i > 0) {

				response.sendRedirect("viewStudent");

			} else {

				response.getWriter().println("Delete Failed");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
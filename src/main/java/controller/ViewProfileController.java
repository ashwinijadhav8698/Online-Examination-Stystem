package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;

@WebServlet("/viewProfile")
public class ViewProfileController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);

			if (session == null || session.getAttribute("studentId") == null) {
				response.sendRedirect("login.html");
				return;
			}

			int studentId = (Integer) session.getAttribute("studentId");

			Connection con = DBConfig.getConnection();

			String sql = "SELECT * FROM students WHERE student_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, studentId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				out.println("<!DOCTYPE html>");
				out.println("<html>");
				out.println("<head>");
				out.println("<title>My Profile</title>");
				
				out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");
				out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");

				out.println("</head>");
				out.println("<body>");

				/* DASHBOARD WRAPPER */
				out.println("<div class='dashboard-container'>");

				/* ================= SIDEBAR START ================= */
				out.println("<div class='sidebar'>");

				out.println("<h2><i class='fa-solid fa-graduation-cap'></i> STUDENT DASHBOARD</h2>");

				out.println("<ul>");

				
				out.println("<li><a href='viewProfile'><i class='fa-solid fa-user'></i> My Profile</a></li>");
				out.println("<li><a href='studentViewExam'><i class='fa-solid fa-file-lines'></i> View Exams</a></li>");
				out.println("<li><a href='viewResult'><i class='fa-solid fa-chart-column'></i> View Result</a></li>");
				out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

				out.println("</ul>");
				out.println("</div>");
				/* ================= SIDEBAR END ================= */

				/* MAIN CONTENT START */
				out.println("<div class='main-content'>");

				out.println("<div class='container'>");
				out.println("<h1>My Profile</h1>");

				out.println("<form action='updateProfile' method='post'>");

				out.println("<input type='hidden' name='id' value='" + rs.getInt("student_id") + "'>");

				out.println("<table>");

				out.println("<tr>");
				out.println("<th>Name</th>");
				out.println("<th>Email</th>");
				out.println("</tr>");

				out.println("<tr>");
				out.println("<td><input type='text' name='name' value='" + rs.getString("student_name") + "'></td>");
				out.println("<td><input type='text' name='email' value='" + rs.getString("email") + "'></td>");
				out.println("</tr>");

				out.println("<tr>");
				out.println("<th>Mobile</th>");
				out.println("<th>Course</th>");
				out.println("</tr>");

				out.println("<tr>");
				out.println("<td><input type='text' name='mobile' value='" + rs.getString("mobile") + "'></td>");
				out.println("<td><input type='text' name='course' value='" + rs.getString("course") + "'></td>");
				out.println("</tr>");

				out.println("</table>");

				out.println("<button type='submit'>Update Profile</button>");

				out.println("</form>");
				out.println("</div>");
				out.println("</div>");
				out.println("</div>");
				out.println("</body>");
				out.println("</html>");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewResult")
public class ViewResultController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);
			int studentId = (Integer) session.getAttribute("studentId");

			Connection con = DBConfig.getConnection();

			String sql = "SELECT e.exam_name, r.obtained_marks, r.percentage, r.status "
					+ "FROM result r INNER JOIN exam e ON r.exam_id = e.exam_id "
					+ "WHERE r.student_id = ?";

			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, studentId);

			ResultSet rs = ps.executeQuery();

			/* ================= HTML START ================= */
			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");
			out.println("<meta charset='UTF-8'>");
			out.println("<title>My Results</title>");
			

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

			out.println("<li><a href='studentDashboard'><i class='fa-solid fa-house'></i> Dashboard</a></li>");
			out.println("<li><a href='viewProfile'><i class='fa-solid fa-user'></i> My Profile</a></li>");
			out.println("<li><a href='studentViewExam'><i class='fa-solid fa-file-lines'></i> View Exams</a></li>");
			out.println("<li><a href='viewResult'><i class='fa-solid fa-chart-column'></i> View Result</a></li>");
			out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

			out.println("</ul>");
			out.println("</div>");
			/* ================= SIDEBAR END ================= */

			/* MAIN CONTENT START */
			out.println("<div class='main-content'>");

			out.println("<div class='form-container'>");
			out.println("<div class='form-box'>");
			out.println("<h2>My Results</h2>");

			out.println("<table>");

			out.println("<tr>");
			out.println("<th>Exam</th>");
			out.println("<th>Marks</th>");
			out.println("<th>Percentage</th>");
			out.println("<th>Status</th>");
			out.println("</tr>");

			while (rs.next()) {

				out.println("<tr>");
				out.println("<td>" + rs.getString("exam_name") + "</td>");
				out.println("<td>" + rs.getInt("obtained_marks") + "</td>");
				out.println("<td>" + rs.getDouble("percentage") + "%</td>");
				out.println("<td>" + rs.getString("status") + "</td>");
				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</div>");
			out.println("</div>");

			out.println("</div>"); // main-content
			out.println("</div>"); // dashboard-container

			out.println("</body>");
			out.println("</html>");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
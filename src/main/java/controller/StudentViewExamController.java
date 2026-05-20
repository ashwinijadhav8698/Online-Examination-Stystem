package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import examDB.DBConfig;

@WebServlet("/studentViewExam")
public class StudentViewExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);

			if (session == null || session.getAttribute("studentId") == null) {

				response.sendRedirect("index.html");
				return;
			}

			// GET LOGGED IN STUDENT ID
			int studentId = (Integer) session.getAttribute("studentId");

			Connection con = DBConfig.getConnection();

			// ONLY ASSIGNED EXAMS
			String sql = "SELECT e.* FROM exam e " + "INNER JOIN student_exam se " + "ON e.exam_id = se.exam_id "
					+ "WHERE se.student_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, studentId);

			ResultSet rs = ps.executeQuery();

			// HTML START
			out.println("<!DOCTYPE html>");

			out.println("<html>");

			out.println("<head>");

			out.println("<meta charset='UTF-8'>");

			out.println("<title>Available Exams</title>");


			out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");

			out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");

			out.println("</head>");
			out.println("<body>");

			/* DASHBOARD WRAPPER */
			out.println("<div class='dashboard-container'>");

			/* ================= SIDEBAR ================= */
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

			/* ================= MAIN CONTENT ================= */
			out.println("<div class='main-content'>");

			out.println("<div class='form-container'>");

			out.println("<div class='form-box'>");

			out.println("<h2>Assigned Exams</h2>");

			out.println("<table>");

			out.println("<tr>");

			out.println("<th>Exam Name</th>");

			out.println("<th>Total Questions</th>");

			out.println("<th>Duration</th>");

			out.println("<th>Action</th>");

			out.println("</tr>");

			boolean found = false;

			while (rs.next()) {

				found = true;

				out.println("<tr>");

				out.println("<td>" + rs.getString("exam_name") + "</td>");

				out.println("<td>" + rs.getInt("total_questions") + "</td>");

				out.println("<td>" + rs.getInt("exam_duration") + " Min</td>");

				out.println("<td>");

				out.println("<a href='studentStartExam?examId=" + rs.getInt("exam_id") + "'>");
				out.println("<button>Start Exam</button>");

				out.println("</a>");

				out.println("</td>");

				out.println("</tr>");
			}

			// IF NO EXAM ASSIGNED
			if (!found) {

				out.println("<tr>");

				out.println("<td colspan='4'>");

				out.println("No Exam Assigned");

				out.println("</td>");

				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</div>");

			out.println("</div>");
			out.println("</div>");
			out.println("</div>");

			out.println("</body>");

			out.println("</html>");

		}

		catch (Exception e) {

			e.printStackTrace();
		}
	}
}
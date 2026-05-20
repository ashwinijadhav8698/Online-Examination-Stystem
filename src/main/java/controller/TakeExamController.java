package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/takeExam")
public class TakeExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int examId = Integer.parseInt(request.getParameter("examId"));

		try {

			Connection con = DBConfig.getConnection();

			String sql = "SELECT * FROM exam WHERE exam_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, examId);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				out.println("<html><head>");
				out.println("<title>Exam</title>");
				out.println("<link rel='stylesheet' href='CSS/form.css'>");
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

				out.println("<h2>Exam Started: " + rs.getString("exam_name") + "</h2>");

				out.println("<p>Duration: " + rs.getInt("exam_duration") + " minutes</p>");

				out.println("<hr>");
				out.println("<p><b>MCQ System will come next step</b></p>");

				out.println("<form action='submitExam' method='post'>");

				out.println("<input type='hidden' name='examId' value='" + examId + "'>");

				out.println("<button type='submit'>Submit Exam</button>");

				out.println("</form>");

				out.println("</div>");
				out.println("</div>");

				out.println("</body></html>");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
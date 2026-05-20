package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import examDB.DBConfig;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/studentDashboard")

public class StudentDashboardController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		int totalExams = 0;

		int completedExams = 0;

		int totalResults = 0;

		String studentName = "";

		try {

			Connection con = DBConfig.getConnection();

			/* SESSION */

			HttpSession session = request.getSession(false);

			if (session == null) {

				response.sendRedirect("index.html");

				return;
			}

			Integer studentId = (Integer) session.getAttribute("studentId");

			if (studentId == null) {

				response.sendRedirect("index.html");

				return;
			}

			studentName = (String) session.getAttribute("studentName");

			/* TOTAL EXAMS */

			PreparedStatement ps1 = con.prepareStatement("select count(*) from exam");

			ResultSet rs1 = ps1.executeQuery();

			if (rs1.next()) {

				totalExams = rs1.getInt(1);
			}

			/* COMPLETED EXAMS */

			PreparedStatement ps2 = con.prepareStatement("select count(*) from result where student_id=?");

			ps2.setInt(1, studentId);

			ResultSet rs2 = ps2.executeQuery();

			if (rs2.next()) {

				completedExams = rs2.getInt(1);
			}

			/* TOTAL RESULTS */

			PreparedStatement ps3 = con.prepareStatement("select count(*) from result where student_id=?");

			ps3.setInt(1, studentId);

			ResultSet rs3 = ps3.executeQuery();

			if (rs3.next()) {

				totalResults = rs3.getInt(1);
			}

			/* HTML */

			out.println("<html>");

			out.println("<head>");

			out.println("<title>");
			out.println("Student Dashboard");
			out.println("</title>");

			out.println("<link rel='stylesheet' href='CSS/admin.css'>");
			out.println(
					"<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");

			out.println("</head>");

			out.println("<body>");

			/* SIDEBAR */

			/* SIDEBAR */

			out.println("<div class='sidebar'>");

			out.println("<h2><i class='fa-solid fa-graduation-cap'></i> STUDENT DASHBOARD</h2>");

			out.println("<ul>");

			out.println("<li><a href='viewProfile'><i class='fa-solid fa-user'></i> My Profile</a></li>");

			out.println("<li><a href='studentViewExam'><i class='fa-solid fa-file-lines'></i> View Exams</a></li>");

			out.println("<li><a href='viewResult'><i class='fa-solid fa-chart-column'></i> View Result</a></li>");

			out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

			out.println("</ul>");

			out.println("</div>");

			/* MAIN */

			out.println("<div class='main-content'>");

			out.println("<h1>WELCOME " + studentName + "</h1>");

			out.println("<div class='cards'>");

			/* CARD 1 */

			out.println("<div class='card'>");

			out.println("<h2>");
			out.println("Available Exams");
			out.println("</h2>");

			out.println("<p>");
			out.println(totalExams);
			out.println("</p>");

			out.println("</div>");

			/* CARD 2 */

			out.println("<div class='card'>");

			out.println("<h2>");
			out.println("Completed Exams");
			out.println("</h2>");

			out.println("<p>");
			out.println(completedExams);
			out.println("</p>");

			out.println("</div>");

			/* CARD 3 */

			out.println("<div class='card'>");

			out.println("<h2>");
			out.println("Results");
			out.println("</h2>");

			out.println("<p>");
			out.println(totalResults);
			out.println("</p>");

			out.println("</div>");

			out.println("</body>");
			out.println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
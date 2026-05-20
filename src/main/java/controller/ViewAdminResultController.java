package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewAdminResult")
public class ViewAdminResultController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			Connection con = DBConfig.getConnection();

			String sql = "SELECT s.student_name, " + "e.exam_name, " + "r.obtained_marks, " + "r.percentage, "
					+ "r.status " + "FROM result r " + "INNER JOIN students s " + "ON r.student_id=s.student_id "
					+ "INNER JOIN exam e " + "ON r.exam_id=e.exam_id";

			PreparedStatement ps = con.prepareStatement(sql);

			ResultSet rs = ps.executeQuery();

			out.println("<html>");

			out.println("<head>");

			out.println("<title>All Results</title>");

			out.println("<link rel='stylesheet' href='CSS/exam.css'>");

/* IMPORTANT: ONLY ONE DASHBOARD CSS */
			

			out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");
			out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");
			out.println("</head>");
			out.println("<body>");

			/* ================= DASHBOARD WRAPPER ================= */
			out.println("<div class='dashboard-container'>");

			/* ================= SIDEBAR ================= */
			out.println("<div class='sidebar'>");

			out.println("<h2><i class='fa-solid fa-user-shield'></i> ADMIN DASHBOARD</h2>");
			out.println("<ul>");

			out.println("<li><a href='addStudent'><i class='fa-solid fa-user-plus'></i> Add Students</a></li>");
			out.println("<li><a href='viewStudent'><i class='fa-solid fa-users'></i> View Students</a></li>");
			out.println("<li><a href='addSubject'><i class='fa-solid fa-book'></i> Add Subject</a></li>");
			out.println("<li><a href='viewSubject'><i class='fa-solid fa-book-open'></i> View Subjects</a></li>");
			out.println("<li><a href='addExam'><i class='fa-solid fa-file-circle-plus'></i> Create Exam</a></li>");
			out.println("<li><a href='viewExam'><i class='fa-solid fa-file-lines'></i> View Exams</a></li>");
			out.println("<li><a href='assignExam'><i class='fa-solid fa-share-from-square'></i> Assign Exam</a></li>");
			out.println("<li><a href='addQuestion'><i class='fa-solid fa-square-plus'></i> Add Questions</a></li>");
			out.println("<li><a href='viewQuestion'><i class='fa-solid fa-list-check'></i> View Questions</a></li>");
			out.println("<li><a href='viewResult'><i class='fa-solid fa-chart-line'></i> View Results</a></li>");
			out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

			out.println("</ul>");
			out.println("</div>");

			/* ================= MAIN CONTENT ================= */
			out.println("<div class='main-content'>");



			out.println("<div class='form-container'>");

			out.println("<div class='form-box'>");

			out.println("<h2>Student Results</h2>");

			out.println("<table>");

			out.println("<tr>");

			out.println("<th>Student Name</th>");

			out.println("<th>Exam Name</th>");

			out.println("<th>Marks</th>");

			out.println("<th>Percentage</th>");

			out.println("<th>Status</th>");

			out.println("</tr>");

			while (rs.next()) {

				out.println("<tr>");

				out.println("<td>" + rs.getString("student_name") + "</td>");

				out.println("<td>" + rs.getString("exam_name") + "</td>");

				out.println("<td>" + rs.getInt("obtained_marks") + "</td>");

				out.println("<td>" + rs.getDouble("percentage") + "%</td>");

				out.println("<td>" + rs.getString("status") + "</td>");

				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</div>");

			out.println("</div>");
			out.println("</div>");
			out.println("</div>");

			out.println("</body>");

			out.println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
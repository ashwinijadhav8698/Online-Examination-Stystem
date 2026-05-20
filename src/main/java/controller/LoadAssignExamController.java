package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/loadAssignExam")
public class LoadAssignExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {

			Connection con = DBConfig.getConnection();

			// GET STUDENTS
			Statement st1 = con.createStatement();
			ResultSet rs1 = st1.executeQuery("SELECT * FROM students");

			// GET EXAMS
			Statement st2 = con.createStatement();
			ResultSet rs2 = st2.executeQuery("SELECT * FROM exam");

			// HTML START
			out.println("<html>");
			out.println("<head>");
			out.println("<title>Assign Exam</title>");
			
			// ONLY ONE CSS FILE
			out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");

			out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");

			out.println("</head>");
			out.println("<body>");

			/* DASHBOARD START */
			out.println("<div class='dashboard-container'>");

			// SIDEBAR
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
			out.println("<li><a href='viewAdminResult'><i class='fa-solid fa-chart-line'></i> View Results</a></li>");
			out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

			out.println("</ul>");
			out.println("</div>");

			// MAIN CONTENT
			out.println("<div class='main-content'>");

			out.println("<div class='form-container'>");
			out.println("<div class='form-box'>");

			out.println("<h2>Assign Exam to Student</h2>");

			out.println("<form action='assignExam' method='post'>");

			// STUDENT DROPDOWN
			out.println("<label>Student</label>");
			out.println("<select name='studentId'>");

			while (rs1.next()) {
				out.println("<option value='" + rs1.getInt("student_id") + "'>" + rs1.getString("student_name")
						+ "</option>");
			}

			out.println("</select>");
			out.println("<br><br>");

			// EXAM DROPDOWN
			out.println("<label>Exam</label>");
			out.println("<select name='examId'>");

			while (rs2.next()) {
				out.println(
						"<option value='" + rs2.getInt("exam_id") + "'>" + rs2.getString("exam_name") + "</option>");
			}

			out.println("</select>");
			out.println("<br><br>");

			// BUTTON
			out.println("<button type='submit'>Assign Exam</button>");

			out.println("</form>");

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
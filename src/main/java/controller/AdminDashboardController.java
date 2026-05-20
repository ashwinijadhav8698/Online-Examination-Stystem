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

@WebServlet("/adminDashboard")
public class AdminDashboardController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		int totalStudents = 0;
		int totalExams = 0;
		int totalResults = 0;

		try {

			Connection con = DBConfig.getConnection();

			// TOTAL STUDENTS
			String studentSql = "SELECT COUNT(*) FROM students";
			PreparedStatement ps1 = con.prepareStatement(studentSql);
			ResultSet rs1 = ps1.executeQuery();

			if (rs1.next()) {
				totalStudents = rs1.getInt(1);
			}

			// TOTAL EXAMS
			String examSql = "SELECT COUNT(*) FROM exam";
			PreparedStatement ps2 = con.prepareStatement(examSql);
			ResultSet rs2 = ps2.executeQuery();

			if (rs2.next()) {
				totalExams = rs2.getInt(1);
			}

			// TOTAL RESULTS
			String resultSql = "SELECT COUNT(*) FROM result";
			PreparedStatement ps3 = con.prepareStatement(resultSql);
			ResultSet rs3 = ps3.executeQuery();

			if (rs3.next()) {
				totalResults = rs3.getInt(1);
			}

			// HTML START
			out.println("<html>");

			out.println("<head>");
			out.println("<meta charset='UTF-8'>");
			out.println("<title>Admin Dashboard</title>");

			// CSS
			out.println("<link rel='stylesheet' href='CSS/admin.css'>");

			out.println(
					"<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");
			out.println("</head>");

			out.println("<body>");

			// SIDEBAR
			out.println("<div class='sidebar'>");

			out.println("<h2><i class='fa-solid fa-user-shield'></i>ADMIN DASHBOARD</h2>");

			out.println("<ul>");
			
			out.println("<li><a href='adminDashboard'><i class='fa-solid fa-user-shield'></i>Admin Dashboard</a></li>");
			out.println("<li><a href='addStudent'><i class='fa-solid fa-user-plus'></i>Add Students</a></li>");

			out.println("<li><a href='viewStudent'><i class='fa-solid fa-users'></i> View Students</a></li>");

			out.println("<li><a href='addSubject'><i class='fa-solid fa-book'></i>Add Subject</a></li>");

			out.println("<li><a href='viewSubject'><i class='fa-solid fa-book-open'></i> View Subjects</a></li>");

			out.println("<li><a href='addExam'><i class='fa-solid fa-file-circle-plus'></i>Create Exam</a></li>");

			out.println("<li><a href='viewExam'><i class='fa-solid fa-file-lines'></i>View Exams</a></li>");

			out.println(
					"<li><a href='loadAssignExam'><i class='fa-solid fa-share-from-square'></i>Assign Exam</a></li>");

			out.println("<li><a href='addQuestion'><i class='fa-solid fa-square-plus'></i>Add Questions</a></li>");

			out.println("<li><a href='viewQuestion'><i class='fa-solid fa-list-check'></i>View Questions</a></li>");

			out.println("<li><a href='viewAdminResult'><i class='fa-solid fa-chart-line'></i> View Result</a></li>");

			out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

			out.println("</ul>");

			out.println("</div>");

			// MAIN CONTENT
			out.println("<div class='main-content'>");

			out.println("<h1>WELCOME ADMIN</h1>");

			out.println("<div class='cards'>");

			out.println("<div class='cards'>");

			// TOTAL STUDENTS
			out.println("<div class='card'>");
			out.println("<div class='icon students-icon'><i class='fa-solid fa-user-graduate'></i></div>");
			out.println("<h2>Total Students</h2>");
			out.println("<p>" + totalStudents + "</p>");
			out.println("</div>");

			// TOTAL EXAMS
			out.println("<div class='card'>");
			out.println("<div class='icon exams-icon'><i class='fa-solid fa-file-pen'></i></div>");
			out.println("<h2>Total Exams</h2>");
			out.println("<p>" + totalExams + "</p>");
			out.println("</div>");

			// TOTAL RESULTS
			out.println("<div class='card'>");
			out.println("<div class='icon result-icon'><i class='fa-solid fa-chart-column'></i></div>");
			out.println("<h2>Total Results</h2>");
			out.println("<p>" + totalResults + "</p>");
			out.println("</div>");

			out.println("</div>");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/assignExam")
public class AssignExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		String msg = request.getParameter("msg");

		out.println("<html>");
		out.println("<head>");
		out.println("<meta charset='UTF-8'>");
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
		out.println("<form class='form-box' action='assignExam' method='post'>");

		out.println("<h2>Assign Exam to Student</h2>");
		out.println("<input type='number' name='studentId' placeholder='Enter Student ID' required>");
		out.println("<input type='number' name='examId' placeholder='Enter Exam ID' required>");
		out.println("<button type='submit'>Assign Exam</button>");

		out.println("</form>");
		out.println("</div>");

		out.println("</div>"); // main-content
		out.println("</div>"); // dashboard-container

		/* SCRIPT */
		out.println("<script>");
		if ("success".equals(msg)) {
			out.println("alert('Exam Assigned Successfully!');");
		} else if ("fail".equals(msg)) {
			out.println("alert('Exam Assignment Failed!');");
		}
		out.println("</script>");

		out.println("</body>");
		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		int studentId = Integer.parseInt(request.getParameter("studentId"));
		int examId = Integer.parseInt(request.getParameter("examId"));

		try {

			Connection con = DBConfig.getConnection();
			String sql = "INSERT INTO student_exam(student_id, exam_id) VALUES (?, ?)";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, studentId);
			ps.setInt(2, examId);

			int i = ps.executeUpdate();

			if (i > 0) {
				response.sendRedirect("assignExam?msg=success");
			} else {
				response.sendRedirect("assignExam?msg=fail");
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("assignExam?msg=fail");
		}
	}
}
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.StudentModel;
import service.StudentServiceImpl;

@WebServlet("/viewStudent")
public class ViewStudentController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		StudentServiceImpl service = new StudentServiceImpl();

		List<StudentModel> list = service.getAllStudents();

		out.println("<html>");

		out.println("<head>");

		out.println("<title>View Students</title>");

		

		out.println("</head>");

		out.println("<body>");
		// IMPORTANT: use ONLY your dashboard css
				out.println("<link rel='stylesheet' href='CSS/viewstudent.css'>");

				out.println(
						"<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");
				out.println("</head>");

				out.println("<body>");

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
				out.println("<li><a href='loadAssignExam'><i class='fa-solid fa-share-from-square'></i> Assign Exam</a></li>");
				out.println("<li><a href='addQuestion'><i class='fa-solid fa-square-plus'></i> Add Questions</a></li>");
				out.println("<li><a href='viewQuestion'><i class='fa-solid fa-list-check'></i> View Questions</a></li>");
				out.println("<li><a href='viewAdminResult'><i class='fa-solid fa-chart-line'></i> View Results</a></li>");
				out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

				out.println("</ul>");
				out.println("</div>");

				/* ================= MAIN CONTENT ================= */
				out.println("<div class='main-content'>");

		out.println("<div class='main-content'>");

		out.println("<div class='form-container'>");

		out.println("<div class='form-box'>");

		out.println("<h2>Student List</h2>");

		out.println("<table>");

		out.println("<tr>");

		out.println("<th>ID</th>");

		out.println("<th>Name</th>");

		out.println("<th>Email</th>");

		out.println("<th>Course</th>");

		out.println("<th>Mobile</th>");

		out.println("<th>Update</th>");

		out.println("<th>Delete</th>");

		out.println("</tr>");

		for (StudentModel s : list) {

			out.println("<tr>");

			out.println("<td>" + s.getStudentId() + "</td>");

			out.println("<td>" + s.getStudentName() + "</td>");

			out.println("<td>" + s.getEmail() + "</td>");

			out.println("<td>" + s.getCourse() + "</td>");

			out.println("<td>" + s.getMobile() + "</td>");

			out.println("<td>");

			out.println("<a href='editStudent?id=" + s.getStudentId() + "' class='update-btn'>Update</a>");

			out.println("</td>");

			out.println("<td>");

			out.println("<a href='deleteStudent?id=" + s.getStudentId() + "' class='delete-btn'>Delete</a>");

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
}
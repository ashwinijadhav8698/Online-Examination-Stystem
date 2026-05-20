package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.SubjectModel;
import service.SubjectServiceImpl;

@WebServlet("/addSubject")
public class SubjectController extends HttpServlet {

	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		String msg = request.getParameter("msg");

		out.println("<html>");

		out.println("<head>");

		out.println("<meta charset='UTF-8'>");

		out.println("<title>Add Subject</title>");

		out.println("<link rel='stylesheet' type='text/css' href='CSS/form.css'>");

		out.println("</head>");

		out.println("<body>");
		
		// IMPORTANT: use ONLY your dashboard css
				out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");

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

		out.println("<div class='form-container'>");

		out.println("<form class='form-box' action='addSubject' method='post'>");

		out.println("<h2>Add Subject</h2>");

		out.println("<input type='text' name='subjectName' "
				+ "placeholder='Enter Subject Name' required>");

		out.println("<button type='submit'>Add Subject</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("<script>");

		if ("success".equals(msg)) {

			out.println("alert('Subject Added Successfully!');");

		} else if ("fail".equals(msg)) {

			out.println("alert('Subject Not Added!');");
		}

		out.println("</script>");

		out.println("</body>");

		out.println("</html>");
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		String name = request.getParameter("subjectName");

		SubjectModel model = new SubjectModel();

		model.setSubjectName(name);

		SubjectServiceImpl service = new SubjectServiceImpl();

		boolean b = service.addSubject(model);

		if (b) {

			response.sendRedirect("addSubject?msg=success");

		} else {

			response.sendRedirect("addSubject?msg=fail");
		}
	}
}
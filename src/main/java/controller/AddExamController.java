package controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.ExamModel;
import service.ExamService;
import service.ExamServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/addExam")
public class AddExamController extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

		res.setContentType("text/html");

		PrintWriter out = res.getWriter();

		String msg = req.getParameter("msg");

		out.println("<html>");

		out.println("<head>");

		out.println("<meta charset='UTF-8'>");

		out.println("<title>Create Exam</title>");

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

		out.println("<form class='form-box' action='addExam' method='post'>");

		out.println("<h2>Create Exam</h2>");

		out.println("<input type='text' name='examName' " + "placeholder='Enter Exam Name' required>");

		out.println("<input type='number' name='subjectId' " + "placeholder='Enter Subject ID' required>");

		out.println("<input type='number' name='duration' " + "placeholder='Enter Duration (Minutes)' required>");

		out.println("<input type='number' name='totalQuestions' " + "placeholder='Enter Total Questions' required>");

		out.println("<button type='submit'>Create Exam</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("<script>");

		if ("success".equals(msg)) {

			out.println("alert('Exam Created Successfully!');");

		} else if ("fail".equals(msg)) {

			out.println("alert('Exam Not Created!');");
		}

		out.println("</script>");

		out.println("</body>");

		out.println("</html>");
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

		String name = req.getParameter("examName");

		int subjectId = Integer.parseInt(req.getParameter("subjectId"));

		int duration = Integer.parseInt(req.getParameter("duration"));

		int total = Integer.parseInt(req.getParameter("totalQuestions"));

		ExamModel model = new ExamModel();

		model.setExamName(name);

		model.setSubjectId(subjectId);

		model.setDuration(duration);

		model.setTotalQuestions(total);

		ExamService service = new ExamServiceImpl();

		boolean result = service.addExam(model);

		if (result) {

			res.sendRedirect("addExam?msg=success");

		} else {

			res.sendRedirect("addExam?msg=fail");
		}
	}
}
package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.QuestionModel;
import service.QuestionService;
import service.QuestionServiceImpl;

@WebServlet("/addQuestion")
public class AddQuestionController extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

		res.setContentType("text/html");

		PrintWriter out = res.getWriter();

		String msg = req.getParameter("msg");

		out.println("<html>");

		out.println("<head>");

		out.println("<meta charset='UTF-8'>");

		out.println("<title>Add Question</title>");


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

		out.println("<form class='form-box' action='addQuestion' method='post'>");

		out.println("<h2>Add Question</h2>");

		out.println("<input type='number' name='examId' " + "placeholder='Enter Exam ID' required>");

		out.println("<input type='text' name='question' " + "placeholder='Enter Question' required>");

		out.println("<input type='text' name='option1' " + "placeholder='Option 1' required>");

		out.println("<input type='text' name='option2' " + "placeholder='Option 2' required>");

		out.println("<input type='text' name='option3' " + "placeholder='Option 3' required>");

		out.println("<input type='text' name='option4' " + "placeholder='Option 4' required>");

		out.println("<input type='text' name='correctAnswer' " + "placeholder='Correct Answer' required>");

		out.println("<button type='submit'>Add Question</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("<script>");

		if ("success".equals(msg)) {

			out.println("alert('Question Added Successfully!');");

		} else if ("fail".equals(msg)) {

			out.println("alert('Question Not Added!');");
		}

		out.println("</script>");

		out.println("</body>");

		out.println("</html>");
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

		int examId = Integer.parseInt(req.getParameter("examId"));

		String question = req.getParameter("question");

		String option1 = req.getParameter("option1");

		String option2 = req.getParameter("option2");

		String option3 = req.getParameter("option3");

		String option4 = req.getParameter("option4");

		String correctAnswer = req.getParameter("correctAnswer");

		QuestionModel model = new QuestionModel();

		model.setExamId(examId);

		model.setQuestionText(question);

		model.setOption1(option1);

		model.setOption2(option2);

		model.setOption3(option3);

		model.setOption4(option4);

		model.setCorrectAnswer(correctAnswer);

		QuestionService service = new QuestionServiceImpl();

		boolean result = service.addQuestion(model);

		if (result) {

			res.sendRedirect("addQuestion?msg=success");

		} else {

			res.sendRedirect("addQuestion?msg=fail");
		}
	}
}
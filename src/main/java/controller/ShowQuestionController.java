package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/showQuestion")

public class ShowQuestionController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);

			/* SESSION CHECK */

			if (session == null) {

				response.sendRedirect("index.html");

				return;
			}

			/* GET QUESTIONS */

			List<Map<String, String>> questions =

					(List<Map<String, String>>) session.getAttribute("questions");

			/* EMPTY QUESTION CHECK */

			if (questions == null || questions.size() == 0) {

				out.println("<h2>");
				out.println("No Questions Found");
				out.println("</h2>");

				return;
			}

			/* USER ANSWERS */

			Map<Integer, String> answers =

					(Map<Integer, String>) session.getAttribute("userAnswers");

			if (answers == null) {

				answers = new HashMap<>();
			}

			/* CURRENT INDEX */

			Integer indexObj =

					(Integer) session.getAttribute("currentIndex");

			int index = 0;

			if (indexObj != null) {

				index = indexObj;
			}

			/* INDEX CHECK */

			if (index < 0) {

				index = 0;
			}

			if (index >= questions.size()) {

				index = questions.size() - 1;
			}

			/* EXAM DURATION */

			Integer durationObj =

					(Integer) session.getAttribute("examDuration");

			int duration = 10;

			if (durationObj != null) {

				duration = durationObj;
			}

			/* CURRENT QUESTION */

			Map<String, String> q =

					questions.get(index);

			/* SELECTED ANSWER */

			String selected = answers.get(index);

			/* HTML START */

			out.println("<html>");

			out.println("<head>");

			out.println("<title>");
			out.println("MCQ Exam");
			out.println("</title>");

			out.println("<link rel='stylesheet' href='CSS/mcq.css'>");

			out.println("</head>");

			out.println("<body>");

			out.println("<div class='exam-container'>");

			out.println("<div class='exam-box'>");

			/* HEADER */

			out.println("<div class='exam-header'>");

			out.println("<h2>");
			out.println("Online MCQ Exam");
			out.println("</h2>");

			out.println("<div class='timer' id='timer'></div>");

			out.println("</div>");

			/* QUESTION NUMBER */

			out.println("<h3>");

			out.println("Question " + (index + 1) + " of " + questions.size());

			out.println("</h3>");

			/* FORM */

			out.println("<form action='nextQuestion' method='post'>");

			/* QUESTION */

			out.println("<div class='question'>");

			out.println(q.get("question"));

			out.println("</div>");

			/* OPTIONS */

			printOption(out, q.get("option1"), selected);

			printOption(out, q.get("option2"), selected);

			printOption(out, q.get("option3"), selected);

			printOption(out, q.get("option4"), selected);

			/* BUTTONS */

			out.println("<div class='buttons'>");

			/* PREVIOUS */

			if (index > 0) {

				out.println("<button type='submit' " + "name='action' " + "value='prev'>");

				out.println("Previous");

				out.println("</button>");
			}

			/* NEXT */

			if (index < questions.size() - 1) {

				out.println("<button type='submit' " + "name='action' " + "value='next'>");

				out.println("Next");

				out.println("</button>");
			}

			/* SUBMIT */

			if (index == questions.size() - 1) {

				out.println("<button type='submit' " + "name='action' " + "value='submit'>");

				out.println("Submit Exam");

				out.println("</button>");
			}

			out.println("</div>");

			out.println("</form>");

			out.println("</div>");

			out.println("</div>");

			/* TIMER SCRIPT */

			out.println("<script>");

			out.println("let time=" + (duration * 60) + ";");

			out.println("setInterval(function(){");

			out.println("let min=Math.floor(time/60);");

			out.println("let sec=time%60;");

			out.println("document.getElementById('timer').innerHTML=" + "min+':'" + "+(sec<10?'0':'')+sec;");

			out.println("time--;");

			/* AUTO SUBMIT */

			out.println("if(time<0){");

			out.println("document.forms[0].action='submitExam';");

			out.println("document.forms[0].method='post';");

			out.println("document.forms[0].submit();");

			out.println("}");

			out.println("},1000);");

			out.println("</script>");

			out.println("</body>");

			out.println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	/* OPTION METHOD */

	private void printOption(PrintWriter out, String option, String selected) {

		String checked = "";

		if (option != null && option.equals(selected)) {

			checked = "checked";
		}

		out.println("<label class='option'>");

		out.println("<input type='radio' " + "name='answer' " + "value='" + option + "' " + checked + "> " + option);

		out.println("</label>");
	}
}
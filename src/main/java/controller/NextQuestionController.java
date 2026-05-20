package controller;

import java.io.IOException;
import java.util.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/nextQuestion")
public class NextQuestionController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession();

		List<Map<String, String>> questions = (List<Map<String, String>>) session.getAttribute("questions");

		Map<Integer, String> answers = (Map<Integer, String>) session.getAttribute("userAnswers");

		int index = (int) session.getAttribute("currentIndex");

		String answer = request.getParameter("answer");

		String action = request.getParameter("action");

		// SAVE ANSWER
		if (answer != null) {

			answers.put(index, answer);
		}

		// NEXT
		if (action.equals("next")) {

			if (index < questions.size() - 1) {

				index++;
			}
		}

		// PREVIOUS
		else if (action.equals("prev")) {

			if (index > 0) {

				index--;
			}
		}

		// SUBMIT
		else if (action.equals("submit")) {

			response.sendRedirect("submitExam");

			return;
		}

		session.setAttribute("currentIndex", index);

		session.setAttribute("userAnswers", answers);

		response.sendRedirect("showQuestion");
	}
}
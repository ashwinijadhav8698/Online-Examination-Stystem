package controller;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/mcqExam")
public class McqExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession();

		int examId = Integer.parseInt(request.getParameter("examId"));

		try {

			Connection con = DBConfig.getConnection();

			String sql = "SELECT * FROM questions WHERE exam_id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, examId);

			ResultSet rs = ps.executeQuery();

			List<Map<String, String>> questions = new ArrayList<>();

			while (rs.next()) {

				Map<String, String> question = new HashMap<>();

				question.put("question", rs.getString("question_text"));
				question.put("option1", rs.getString("option1"));
				question.put("option2", rs.getString("option2"));
				question.put("option3", rs.getString("option3"));
				question.put("option4", rs.getString("option4"));
				question.put("answer", rs.getString("correct_answer"));

				questions.add(question);
			}

			// DEBUG (VERY IMPORTANT)
			System.out.println("QUESTIONS LOADED = " + questions.size());

			if (questions.size() == 0) {
				response.getWriter().println("<h2>No Questions Found in DB</h2>");
				return;
			}

			session.setAttribute("questions", questions);
			session.setAttribute("currentIndex", 0);
			session.setAttribute("userAnswers", new HashMap<Integer, String>());
			session.setAttribute("examId", examId);

			response.sendRedirect("showQuestion");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
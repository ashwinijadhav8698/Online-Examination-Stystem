package controller;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import examDB.DBConfig;

@WebServlet("/studentStartExam")
public class StudentStartExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		int examId = Integer.parseInt(request.getParameter("examId"));

		HttpSession session = request.getSession();

		try {

			Connection con = DBConfig.getConnection();

			// FETCH EXAM DURATION
			String examSql = "SELECT exam_duration " + "FROM exam " + "WHERE exam_id=?";

			PreparedStatement examPs = con.prepareStatement(examSql);

			examPs.setInt(1, examId);

			ResultSet examRs = examPs.executeQuery();

			int duration = 10;

			if (examRs.next()) {

				duration = examRs.getInt("exam_duration");
			}

			// FETCH QUESTIONS
			String sql = "SELECT * FROM questions " + "WHERE exam_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, examId);

			ResultSet rs = ps.executeQuery();

			List<Map<String, String>> questions = new ArrayList<>();

			while (rs.next()) {

				Map<String, String> q = new HashMap<>();

				q.put("question", rs.getString("question_text"));

				q.put("option1", rs.getString("option1"));

				q.put("option2", rs.getString("option2"));

				q.put("option3", rs.getString("option3"));

				q.put("option4", rs.getString("option4"));

				q.put("answer", rs.getString("correct_answer"));

				questions.add(q);
			}

			// STORE SESSION
			session.setAttribute("questions", questions);

			session.setAttribute("examId", examId);

			session.setAttribute("examDuration", duration);

			session.setAttribute("currentIndex", 0);

			session.setAttribute("userAnswers", new HashMap<Integer, String>());

			response.sendRedirect("showQuestion");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
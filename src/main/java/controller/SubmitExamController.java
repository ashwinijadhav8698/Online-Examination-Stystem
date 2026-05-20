package controller;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import examDB.DBConfig;

@WebServlet("/submitExam")
public class SubmitExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		processExam(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

		processExam(request, response);
	}

	private void processExam(HttpServletRequest request, HttpServletResponse response) throws IOException {

		HttpSession session = request.getSession();

		try {

			int studentId = (Integer) session.getAttribute("studentId");

			int examId = (Integer) session.getAttribute("examId");

			List<Map<String, String>> questions = (List<Map<String, String>>) session.getAttribute("questions");

			Map<Integer, String> answers = (Map<Integer, String>) session.getAttribute("userAnswers");

			int correct = 0;

			for (int i = 0; i < questions.size(); i++) {

				String correctAns = questions.get(i).get("answer");

				String userAns = answers.get(i);

				if (correctAns != null && correctAns.equals(userAns)) {

					correct++;
				}
			}

			int total = questions.size();

			double percent = (correct * 100.0) / total;

			String status = (percent >= 40) ? "PASS" : "FAIL";

			Connection con = DBConfig.getConnection();

			String sql = "INSERT INTO result " + "(student_id,exam_id,total_marks,"
					+ "obtained_marks,percentage,status) " + "VALUES (?,?,?,?,?,?)";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, studentId);
			ps.setInt(2, examId);
			ps.setInt(3, total);
			ps.setInt(4, correct);
			ps.setDouble(5, percent);
			ps.setString(6, status);

			ps.executeUpdate();

			response.setContentType("text/html");

			response.getWriter().println("<html>");

			response.getWriter().println("<head>");

			response.getWriter().println("<link rel='stylesheet' href='CSS/mcq.css'>");

			response.getWriter().println("</head>");

			response.getWriter().println("<body>");

			response.getWriter().println("<div class='exam-container'>");

			response.getWriter().println("<div class='exam-box'>");

			response.getWriter().println("<h2>Exam Result</h2>");

			response.getWriter().println("<h3>Total Questions : " + total + "</h3>");

			response.getWriter().println("<h3>Correct Answers : " + correct + "</h3>");

			response.getWriter().println("<h3>Percentage : " + String.format("%.2f", percent) + "%</h3>");

			response.getWriter().println("<h3>Status : " + status + "</h3>");

			response.getWriter().println("<br><a href='studentDashboard'>");

			response.getWriter().println("<button>Back To Dashboard</button>");

			response.getWriter().println("</a>");

			response.getWriter().println("</div>");

			response.getWriter().println("</div>");

			response.getWriter().println("</body>");

			response.getWriter().println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
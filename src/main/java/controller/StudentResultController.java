package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import examDB.DBConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/studentResult")
public class StudentResultController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		try {

			HttpSession session = request.getSession(false);

			int studentId = (Integer) session.getAttribute("studentId");

			Connection con = DBConfig.getConnection();

			String sql = "SELECT e.exam_name, r.obtained_marks, " + "r.percentage, r.status " + "FROM result r "
					+ "INNER JOIN exam e " + "ON r.exam_id = e.exam_id " + "WHERE r.student_id=?";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, studentId);

			ResultSet rs = ps.executeQuery();

			out.println("<html>");

			out.println("<head>");

			out.println("<title>My Results</title>");

			out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");

			out.println("</head>");

			out.println("<body class='result-page'>");
			
			out.println("<div class='form-container'>");

			out.println("<div class='form-box'>");

			out.println("<h2>My Results</h2>");

			out.println("<table>");
			

			out.println("<tr>");

			out.println("<th>Exam Name</th>");

			out.println("<th>Marks</th>");

			out.println("<th>Percentage</th>");

			out.println("<th>Status</th>");

			out.println("</tr>");

			while (rs.next()) {

				out.println("<tr>");

				out.println("<td>" + rs.getString("exam_name") + "</td>");

				out.println("<td>" + rs.getInt("obtained_marks") + "</td>");

				out.println("<td>" + rs.getDouble("percentage") + "%</td>");

				out.println("<td>" + rs.getString("status") + "</td>");

				out.println("</tr>");
			}

			out.println("</table>");

			out.println("</div>");

			out.println("</div>");

			out.println("</body>");

			out.println("</html>");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
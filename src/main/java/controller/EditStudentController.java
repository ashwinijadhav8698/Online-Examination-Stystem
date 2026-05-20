package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.StudentModel;
import service.StudentServiceImpl;

@WebServlet("/editStudent")
public class EditStudentController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)

			throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		StudentServiceImpl service = new StudentServiceImpl();

		StudentModel s = service.getStudentById(id);

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		if (s == null) {

			out.println("<h2>Student not found</h2>");
			return;
		}

		out.println("<html>");

		out.println("<head>");

		out.println("<title>Edit Student</title>");

		// ✅ USE YOUR EXISTING CSS
		out.println("<link rel='stylesheet' href='CSS/form.css'>");

		out.println("</head>");

		out.println("<body>");

		out.println("<div class='form-container'>");

		out.println("<div class='form-box'>");

		out.println("<h2>Update Student</h2>");

		out.println("<form action='updateStudent' method='post'>");

		out.println("<input type='hidden' name='id' value='" + s.getStudentId() + "'>");

		out.println(
				"<input type='text' name='name' value='" + s.getStudentName() + "' placeholder='Enter Name' required>");

		out.println(
				"<input type='email' name='email' value='" + s.getEmail() + "' placeholder='Enter Email' required>");

		out.println("<input type='password' name='password' value='" + s.getPassword()
				+ "' placeholder='Enter Password' required>");

		out.println("<input type='text' name='course' value='" + s.getCourse() + "' placeholder='Enter Course'>");

		out.println("<input type='text' name='mobile' value='" + s.getMobile() + "' placeholder='Enter Mobile'>");

		out.println("<button type='submit'>Update Student</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("</div>");

		out.println("</body>");

		out.println("</html>");
	}
}
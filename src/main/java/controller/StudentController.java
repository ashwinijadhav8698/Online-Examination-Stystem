package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.StudentModel;
import service.StudentServiceImpl;

@WebServlet("/register")
public class StudentController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)

			throws ServletException, IOException {

		String name = request.getParameter("name");

		String email = request.getParameter("email");

		String password = request.getParameter("password");

		String course = request.getParameter("course");

		String mobile = request.getParameter("mobile");

		StudentModel model = new StudentModel();

		model.setStudentName(name);

		model.setEmail(email);

		model.setPassword(password);

		model.setCourse(course);

		model.setMobile(mobile);

		StudentServiceImpl service = new StudentServiceImpl();

		boolean b = service.isAddStudent(model);

		if (b) {

			response.sendRedirect("index.html");

		} else {

			response.getWriter().println("Registration Failed");
		}
	}
}
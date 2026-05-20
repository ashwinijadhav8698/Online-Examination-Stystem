package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.ExamServiceImpl;

@WebServlet("/deleteExam")
public class DeleteExamController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		ExamServiceImpl service = new ExamServiceImpl();

		boolean b = service.deleteExam(id);

		if (b) {

			response.sendRedirect("viewExam");

		} else {

			response.getWriter().println("Exam Not Deleted");
		}
	}
}
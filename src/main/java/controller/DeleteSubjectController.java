package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import service.SubjectServiceImpl;

@WebServlet("/deleteSubject")
public class DeleteSubjectController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		int id = Integer.parseInt(request.getParameter("id"));

		SubjectServiceImpl service = new SubjectServiceImpl();

		service.deleteSubject(id);

		response.sendRedirect("viewSubject");
	}
}
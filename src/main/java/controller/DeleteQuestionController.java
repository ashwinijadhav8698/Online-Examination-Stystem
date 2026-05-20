package controller;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.QuestionServiceImpl;

@WebServlet("/deleteQuestion")
public class DeleteQuestionController extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {

		int id = Integer.parseInt(req.getParameter("id"));

		QuestionServiceImpl service = new QuestionServiceImpl();

		service.deleteQuestion(id);

		res.sendRedirect("viewQuestion");
	}
}
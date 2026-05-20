package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import service.AdminServiceImpl;

@WebServlet("/adminLogin")
public class AdminLoginController extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)

			throws ServletException, IOException {

		String email = request.getParameter("email");

		String password = request.getParameter("password");

		AdminServiceImpl service = new AdminServiceImpl();

		boolean b = service.isAdminLogin(email, password);

		if (b) {

			HttpSession session = request.getSession();

			session.setAttribute("admin", email);

			response.sendRedirect("adminDashboard");

		} else {

			response.getWriter().println("Invalid Admin Login");
		}
	}
}
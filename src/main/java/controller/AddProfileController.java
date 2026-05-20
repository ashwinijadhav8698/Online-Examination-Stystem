package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/profile")
public class AddProfileController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		String msg = request.getParameter("msg");

		out.println("<html>");

		out.println("<head>");

		out.println("<meta charset='UTF-8'>");

		out.println("<title>Student Profile</title>");

		out.println("<link rel='stylesheet' href='CSS/dashboard.css'>");
		out.println(
				"<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css'>");

		out.println("</head>");
		out.println("<body>");

		/* DASHBOARD WRAPPER */
		out.println("<div class='dashboard-container'>");

		/* ================= SIDEBAR START ================= */
		out.println("<div class='sidebar'>");

		out.println("<h2><i class='fa-solid fa-graduation-cap'></i> STUDENT DASHBOARD</h2>");

		out.println("<ul>");

		out.println("<li><a href='studentDashboard'><i class='fa-solid fa-house'></i> Dashboard</a></li>");
		out.println("<li><a href='viewProfile'><i class='fa-solid fa-user'></i> My Profile</a></li>");
		out.println("<li><a href='studentViewExam'><i class='fa-solid fa-file-lines'></i> View Exams</a></li>");
		out.println("<li><a href='viewResult'><i class='fa-solid fa-chart-column'></i> View Result</a></li>");
		out.println("<li><a href='logout'><i class='fa-solid fa-right-from-bracket'></i> Logout</a></li>");

		out.println("</ul>");
		out.println("</div>");
		/* ================= SIDEBAR END ================= */

		/* MAIN CONTENT START */
		out.println("<div class='main-content'>");

		out.println("<div class='container'>");

		out.println("<h1>My Profile</h1>");

		out.println("<form action='updateProfile' method='post'>");

		out.println("<label>Name</label>");

		out.println("<input type='text' name='name' " + "placeholder='Enter Name'>");

		out.println("<label>Email</label>");

		out.println("<input type='email' name='email' " + "placeholder='Enter Email'>");

		out.println("<label>Mobile</label>");

		out.println("<input type='text' name='mobile' " + "placeholder='Enter Mobile'>");

		out.println("<label>Roll No</label>");

		out.println("<input type='text' name='rollno' " + "placeholder='Enter Roll No'>");

		out.println("<button type='submit'>Update Profile</button>");

		out.println("</form>");

		out.println("</div>");

		out.println("<script>");

		if ("success".equals(msg)) {

			out.println("alert('Profile Updated Successfully!');");

		} else if ("fail".equals(msg)) {

			out.println("alert('Profile Update Failed!');");
		}

		out.println("</script>");

		out.println("</div>");

		out.println("</div>");

		out.println("</body>");

		out.println("</html>");
	}
}
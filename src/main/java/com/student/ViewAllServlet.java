package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.student.DAO.studentDAO;
import com.student.DAPImpl.studentDAOImpl;
import com.student.models.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewAll")
public class ViewAllServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		String email = req.getParameter("email");

		studentDAO sdao = new studentDAOImpl();
		List<Student> studentList = sdao.viewAll();

		if (studentList.size() != 0) 
		{
			out.println("<!DOCTYPE html>");
			out.println("<html>");
			out.println("<head>");
			out.println("<meta charset='UTF-8'>");
			out.println("<title>All Students</title>");
			// Link to CSS file
			out.println("<link rel='stylesheet' type='text/css' href='TableStyle.css'>");
			
			out.println("<h2 style='text-align:center;'>All Users</h2>");
			out.println("<table border='1'>");
			out.println("<tr><th>names</th><th>email</th><th>course</th><th>fee</th><th>Update</th><th>Delete</th></tr>");

			for(Student student:studentList)
			{
				out.println("<tr>");
				out.println("<td>" + student.getName() + "</td>");
				out.println("<td>" + student.getEmail() + "</td>");
				out.println("<td>" + student.getCourse() + "</td>");
				out.println("<td>" + student.getFee() + "</td> ");
				out.println("<td><a href='update-student.jsp?email=" + student.getEmail() +
						"' onclick=\"return confirm('Update this student?');\">Update</a></td>");

				out.println("<td><a href='callingDelete?email=" + student.getEmail() +
						"' onclick=\"return confirm('Delete this student?');\">Delete</a></td>");


				out.println("</tr>");

			} 
			out.println("<tr>");
			out.println("<td colspan='6' style='text-align:center;'>"
					+ "<a class='add-btn' href='add-student.jsp'>ADD</a></td>");
			out.println("</tr>");
			out.println("</table>");
			out.println("</head>");
			out.println("<body>");

		}
		else 
		{
			out.println("<h3 style='color:red;'>No student found with email: " + email + "</h3>");
		}


	}
}






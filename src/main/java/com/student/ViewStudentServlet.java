package com.student;

import java.io.IOException;
import java.io.PrintWriter;

import com.student.DAO.studentDAO;
import com.student.DAPImpl.studentDAOImpl;
import com.student.models.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewStudent")
public class ViewStudentServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		String email = req.getParameter("email");
		
		studentDAO sdao = new studentDAOImpl();
		Student student = sdao.viewStudent(email);
		
		PrintWriter out = resp.getWriter();
		
		if (student != null) {
		    out.println("<h2>Student Details</h2>");
		    out.println("<table>");
		    out.println("<tr><th >name</th>"
		    		+ "	<th>email</th>"
		    		+ "	<th>course</th>"
		    		+ "	<th>fee</th>"
		    		+ "</tr>");
		    
		    
		    out.println("<tr> <td> </b> " + student.getName() + "</td>");
		    out.println("<td></b> " + student.getEmail() + "</td>");
		    out.println("<td></b> " + student.getCourse() + "</td>");
		    out.println("<td></b> " + student.getFee() + "</td> </tr>");
		    
		    out.println("</table>");
		    RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
		    rd.include(req, resp);
		    return;
		} else {
		    out.println("<h3 style='color:red;'>No student found with email: " + email + "</h3>");
		}

		
	}
}

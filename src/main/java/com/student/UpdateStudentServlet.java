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

@WebServlet("/callingUpdate")
public class UpdateStudentServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter writer = resp.getWriter();
		String email = req.getParameter("email");
		String course = req.getParameter("course");
		String feeStr = req.getParameter("fee");
		
		
		if (email == null || email.trim().isEmpty() ||
				course == null || course.trim().isEmpty() ||
				feeStr == null || feeStr.trim().isEmpty()) 
			{

			writer.println("<h3 style='color:red'>Please enter all details </h3>");
			RequestDispatcher rd = req.getRequestDispatcher("update-student.jsp");
			rd.include(req, resp);
			return;
		}
		
		int fee = 0;
		try {
			fee = Integer.parseInt(feeStr);
		} catch (NumberFormatException e) {
			writer.println("<h3 style='color:red'> Fee must be a valid number </h3>");
			RequestDispatcher rd = req.getRequestDispatcher("update-student.jsp");
			rd.include(req, resp);
			return;
		}
			
		
		
		
		Student s = new Student(email, course, fee);
		studentDAO sdao = new studentDAOImpl();
		sdao.updateStudent(s);
		
		writer.println("<h3 style='color:green'> Hi update successfull </h3>");
		
		RequestDispatcher rd = req.getRequestDispatcher("viewAll");
		rd.include(req, resp);
		
		
	}
	
}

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

@WebServlet("/callingDelete")
public class DeleteStudentServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		String email = req.getParameter("email");
		
		Student s = new Student(email);
		studentDAO sdao = new studentDAOImpl();
		sdao.deleteStudent(email);
		
		PrintWriter out = resp.getWriter();
		out.println("<h3 style='color:green'> Hi, student deleted successfully  </h3>");
		
		RequestDispatcher rd = req.getRequestDispatcher("viewAll");
		rd.include(req, resp);
	}
}

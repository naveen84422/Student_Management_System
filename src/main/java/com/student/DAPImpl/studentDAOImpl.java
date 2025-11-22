package com.student.DAPImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.DAO.studentDAO;
import com.student.models.Student;
import com.student.util.DBconnection;

public class studentDAOImpl implements studentDAO{

	private String ADD = " Insert into student(name,email,course,fee) values(?,?,?,?); ";
	private String VIEW = " SELECT * FROM student WHERE email = ?; ";
	private String UPDATE = "update student set course=?, fee=? where email=?; ";
	private String DELETE = "delete from student where email=?; ";
	private String VIEW_ALL = "Select * from student; ";


	@Override
	public List viewAll() {

		List<Student> studentList = new ArrayList<Student>();
		
		Connection connection = DBconnection.getConnection();
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(VIEW_ALL);
			 ResultSet res = preparedStatement.executeQuery();
			
			while(res.next())
			{
				String name = res.getString("name");
				String email = res.getString("email");
				String course = res.getString("course");
				int fee = res.getInt("fee");
				
				Student s = new Student(name, email, course, fee);
				studentList.add(s);
			}
			
		} catch (SQLException e) 
		{

			e.printStackTrace();
		}
		
		return studentList;
	}




	@Override
	public void addStudent(Student s) {

		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(ADD);)
		{
			preparedStatement.setString(1, s.getName());
			preparedStatement.setString(2, s.getEmail());
			preparedStatement.setString(3, s.getCourse());
			preparedStatement.setInt(4, s.getFee());

			int i = preparedStatement.executeUpdate();
			System.out.println(i);
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}

	}




	@Override
	public Student viewStudent(String n) {

		Student student = null;  // Initialize to null

		try (Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(VIEW)) {

			preparedStatement.setString(1, n);

			ResultSet res = preparedStatement.executeQuery();

			if (res.next()) {  // Use if instead of while since you expect one student
				String name = res.getString("name");
				String email = res.getString("email");
				String course = res.getString("course");
				int fee = res.getInt("fee");

				student = new Student(name, email, course, fee);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return student;
	}






	@Override
	public void updateStudent(Student s) {

		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);)
		{
			System.out.println("started");
			preparedStatement.setString(1, s.getCourse());
			preparedStatement.setInt(2, s.getFee());
			preparedStatement.setString(3, s.getEmail());
			
			int i = preparedStatement.executeUpdate();
			System.out.println("ended");
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}

	}

	



	
	





	@Override
	public void deleteStudent(String email) {

		try(Connection connection = DBconnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE);)
		{
			preparedStatement.setString(1, email);

			int i = preparedStatement.executeUpdate();
		}

		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}




	




	

}


package com.student.DAO;

import java.util.List;

import com.student.models.Student;

public interface studentDAO {

	void addStudent(Student s);
	Student viewStudent(String email);
	void updateStudent(Student s);
	void deleteStudent(String name);
	List<Student> viewAll();
}

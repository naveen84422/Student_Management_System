package com.student.models;


public class Student {
	
	int id;
	String name;
	String email;
	String course;
	int fee;
	
	public Student() {

	}

	
	public Student(String email) {
		super();
		this.email = email;
	}


	public Student(String email, String course, int fee) {
		super();
		this.email = email;
		this.course = course;
		this.fee = fee;
	}

	public Student(String name, String email, String course, int fee) {
		super();
		this.name = name;
		this.email = email;
		this.course = course;
		this.fee = fee;
	}

	public Student(int id, String name, String email, String course, int fee) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.course = course;
		this.fee = fee;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getFee() {
		return fee;
	}

	public void setFee(int fee) {
		this.fee = fee;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", course=" + course + ", fee=" + fee
				+ "]";
	}
	
	

}

package com.studentmanagement.service;

import java.util.List;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Student;

public class StudentService {
	
	private StudentDAO studentDAO =new StudentDAO();
	
	public boolean addStudent(Student student) {
		return studentDAO.addStudent(student);
	}
	
	public List<Student> vielAllStudents(){
		return studentDAO.viewAllStudents();
	}
	
	public Student searchStudentById(int id) {
		return studentDAO.searchStudentById(id);
	}
	
	public boolean updateStudent(Student student) {

	    return studentDAO.updateStudent(student);
	}
	
	public boolean deleteStudent(int id) {

	    return studentDAO.deleteStudent(id);

	}
	
	public boolean studentEmailExists(String email) {
	    return studentDAO.studentEmailExists(email);
	}
	
	public List<Student> searchStudentsByCourse(String course) {
	    return studentDAO.searchStudentsByCourse(course);
	}
	
	
	

}

package com.studentmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.studentmanagement.db.DBConnection;
import com.studentmanagement.model.Student;

public class StudentDAO {

	public boolean addStudent(Student student) {
		String sql = "INSERT INTO students (name,age,course,email,phone) VALUES(?,?,?,?,?)";
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setString(1,student.getName());
			ps.setInt(2,student.getAge());
			ps.setString(3,student.getCourse());
			ps.setString(4,student.getEmail());
			ps.setString(5,student.getPhone());
			int rows = ps.executeUpdate();
			
			ps.close();
			connection.close();
			return rows > 0;
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
		return false;		
	}
	
	
	public List<Student> viewAllStudents(){
		List<Student> studentList = new ArrayList<>();
		String sql = "SELECT * FROM students";
		try {
	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Student student = new Student();

	            student.setId(rs.getInt("id"));
	            student.setName(rs.getString("name"));
	            student.setAge(rs.getInt("age"));
	            student.setCourse(rs.getString("course"));
	            student.setEmail(rs.getString("email"));
	            student.setPhone(rs.getString("phone"));

	            studentList.add(student);

	        }

	        rs.close();
	        ps.close();
	        connection.close();

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return studentList;
	}
		
	
	
	public Student searchStudentById(int id) {

	    String sql = "SELECT * FROM students WHERE id=?";

	    try {

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            Student student = new Student();

	            student.setId(rs.getInt("id"));
	            student.setName(rs.getString("name"));
	            student.setAge(rs.getInt("age"));
	            student.setCourse(rs.getString("course"));
	            student.setEmail(rs.getString("email"));
	            student.setPhone(rs.getString("phone"));

	            rs.close();
	            ps.close();
	            connection.close();

	            return student;
	        }

	        rs.close();
	        ps.close();
	        connection.close();

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return null;
	}
	
	public boolean updateStudent(Student student) {

	    String sql = "UPDATE students SET name=?, age=?, course=?, email=?, phone=? WHERE id=?";

	    try {

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setString(1, student.getName());
	        ps.setInt(2, student.getAge());
	        ps.setString(3, student.getCourse());
	        ps.setString(4, student.getEmail());
	        ps.setString(5, student.getPhone());
	        ps.setInt(6, student.getId());

	        int rows = ps.executeUpdate();

	        ps.close();
	        connection.close();

	        return rows > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;
	}
	
	public boolean deleteStudent(int id) {

	    String sql = "DELETE FROM students WHERE id = ?";

	    try {

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        ps.close();
	        connection.close();

	        return rows > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;
	}
	
	
	public boolean studentEmailExists(String email) {

	    String sql = "SELECT * FROM students WHERE email = ?";

	    try {

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setString(1, email);

	        ResultSet rs = ps.executeQuery();

	        boolean exists = rs.next();

	        rs.close();
	        ps.close();
	        connection.close();

	        return exists;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	}
	
	public List<Student> searchStudentsByCourse(String course) {

	    List<Student> studentList = new ArrayList<>();

	    String sql = "SELECT * FROM students WHERE course = ?";

	    try {

	        Connection connection = DBConnection.getConnection();

	        PreparedStatement ps = connection.prepareStatement(sql);

	        ps.setString(1, course);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Student student = new Student();

	            student.setId(rs.getInt("id"));
	            student.setName(rs.getString("name"));
	            student.setAge(rs.getInt("age"));
	            student.setCourse(rs.getString("course"));
	            student.setEmail(rs.getString("email"));
	            student.setPhone(rs.getString("phone"));

	            studentList.add(student);
	        }

	        rs.close();
	        ps.close();
	        connection.close();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return studentList;
	}
	
	}


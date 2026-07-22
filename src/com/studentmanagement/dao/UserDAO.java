package com.studentmanagement.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.studentmanagement.db.DBConnection;
import com.studentmanagement.model.User;

public class UserDAO {

	public boolean registerUser (User user) {
		String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";
		try {
			Connection connection =DBConnection.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setString(1,user.getName());
			ps.setString(2,user.getEmail());
			ps.setString(3,user.getPassword());
			
			int rows = ps.executeUpdate();
			ps.close();
			connection.close();
			
			return rows > 0;
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
		return false;
		
	}
	
	public boolean emailAlreadyExists(String email) {
		String sql = "SELECT * FROM users WHERE email = ?";
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setString(1, email);
			ResultSet rs = ps.executeQuery();
			boolean exists = rs.next();
			
			rs.close();
			ps.close();
			return exists;
		}catch(SQLException ex) {
			ex.printStackTrace();
		}
		return false;
	}
	
	public User loginUser(String email, String password) {
		String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
		try {
			Connection connection = DBConnection.getConnection();
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setString(1, email);
			ps.setString(2, password);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				User user = new User();
				user.setId(rs.getInt("Id"));
	            user.setName(rs.getString("name"));
	            user.setEmail(rs.getString("email"));
	            user.setPassword(rs.getString("password"));
				
	            rs.close();
	            ps.close();
	            connection.close();
	            
	            return user;
			}
			rs.close();
			ps.close();
			connection.close();
		}
		catch(SQLException ex) {
			ex.printStackTrace();
		}
		return null;
	}
	
}

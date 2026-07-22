package com.studentmanagement.service;

import com.studentmanagement.dao.UserDAO;
import com.studentmanagement.model.User;

public class UserService {
	private UserDAO userDAO = new UserDAO();
	
	public boolean register(User user) {
		return userDAO.registerUser(user);
	}
	
	public boolean emailAlreadyExists(String email) {
		System.out.println("Email Already Exists");
		return userDAO.emailAlreadyExists(email);
	}
	
	public User login(String email, String password) {
		return userDAO.loginUser(email, password);
	}
}

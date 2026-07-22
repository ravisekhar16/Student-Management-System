package com.studentmanagement.util;
import java.util.regex.Pattern;


public class Validation {

	//Name VAlidation
	public static boolean isValidName(String name) {
		return name != null
				&& !name.trim().isEmpty()
				&& name.matches("[A-Za-z]+");
	}
	
	//Email Validation
	public static boolean isEmailValid(String email) {
		String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
		return email != null 
				&& Pattern.matches(emailRegex,email);
	}
	
	//Phone Validation
	public static boolean isPhoneValid(String phone) {

	    return phone != null
	            && phone.matches("^[6-9]\\d{9}$");

	}
	
	//Age Validation
	public static boolean isAgeValid(int age) {
		return age >= 18 && age <=100;
	}

	public static boolean isValidPassword(String password) {
        return password != null
                && password.length() >= 8;
	}
}

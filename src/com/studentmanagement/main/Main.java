package com.studentmanagement.main;

import java.util.List;
import java.util.Scanner;

import com.studentmanagement.model.Student;
import com.studentmanagement.model.User;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.service.UserService;
import com.studentmanagement.util.PasswordUtil;
import com.studentmanagement.util.Validation;

public class Main {


	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        StudentService studentService = new StudentService();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice: ");

            int choice;
            try {
            	choice = scanner.nextInt();
            }catch (Exception ex){
            	System.out.println("Invalid input! Please enter a number.");
            	scanner.nextLine();
            	continue;
            }
            

            switch (choice) {

            // ================= REGISTER =================

            case 1:

                scanner.nextLine();

                System.out.print("Enter Name: ");
                String studentName = scanner.nextLine();
                if (!Validation.isValidName(studentName)) {
                    System.out.println("Invalid Name! Only alphabets and spaces are allowed.");
                    break;
                }

                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                if (userService.emailAlreadyExists(email)) {
                    System.out.println("Email already exists. Please Login.");
                    break;
                }
                if (!Validation.isEmailValid(email)) {
                    System.out.println("Invalid Email Format.");
                    break;
                }

                System.out.print("Enter Password: ");
                String password = scanner.nextLine();
                
                
                String hashPassword = PasswordUtil.hashPassword(password);
                User user = new User(studentName, email, hashPassword);

                if (userService.register(user)) {
                    System.out.println("Registration Successful.");
                } else {
                    System.out.println("Registration Failed.");
                }
                if (!Validation.isValidPassword(password)) {
                    System.out.println("Password must contain at least 8 characters.");
                    break;
                }

                break;

            // ================= LOGIN =================

            case 2:

                scanner.nextLine();

                System.out.print("Enter Email: ");
                String loginEmail = scanner.nextLine();

                System.out.print("Enter Password: ");
                String loginPassword = scanner.nextLine();
                String hashedLoginPassword = PasswordUtil.hashPassword(loginPassword);

                User loggedInUser = userService.login(loginEmail, hashedLoginPassword);

                if (loggedInUser != null) {

                    System.out.println("\nLogin Successful.");
                    System.out.println("Welcome " + loggedInUser.getName());

                    // ================= DASHBOARD =================

                    while (true) {

                        System.out.println("\n======================================");
                        System.out.println("         STUDENT DASHBOARD");
                        System.out.println("======================================");
                        System.out.println("1. Add Student");
                        System.out.println("2. View All Students");
                        System.out.println("3. Search Student");
                        System.out.println("4. Update Student");
                        System.out.println("5. Delete Student");
                        System.out.println("6. Search Students by Course");
                        System.out.println("7. Logout");
                        System.out.print("Enter Your Choice: ");

                        int studentChoice;
                        try {
                        	studentChoice = scanner.nextInt();
                        }catch (Exception ex) {
                        	System.out.println("Invalid input! Please enter a number.");
                        	scanner.nextLine();
                        	continue;
                        }

                        switch (studentChoice) {

                        case 1:

                            scanner.nextLine();

                            System.out.print("Enter Student Name: ");
                            String name = scanner.nextLine();
                            if (!Validation.isValidName(name)) {
                                System.out.println("Invalid Name! Only alphabets and spaces are allowed.");
                                break;
                            }

                            System.out.print("Enter Age: ");
                            int age = scanner.nextInt();
                            scanner.nextLine();
                            if (!Validation.isAgeValid(age)) {
                                System.out.println("Age must be between 18 and 100.");
                                break;
                            }

                            System.out.print("Enter Course: ");
                            String course = scanner.nextLine();

                            System.out.print("Enter Email: ");
                            String studentEmail = scanner.nextLine();
                            if (!Validation.isEmailValid(studentEmail)) {
                                System.out.println("Invalid Email Format.");
                                break;
                            }
                            if (studentService.studentEmailExists(studentEmail)) {
                                System.out.println("Student email already exists.");
                                break;
                            }

                            System.out.print("Enter Phone: ");
                            String phone = scanner.nextLine();
                            if (!Validation.isPhoneValid(phone)) {
                            	System.out.println("Invalid Indian mobile number. It must start with 6, 7, 8, or 9 and contain exactly 10 digits.");
                                break;
                            }

                            Student student = new Student(
                                    name,
                                    age,
                                    course,
                                    studentEmail,
                                    phone
                            );

                            if (studentService.addStudent(student)) {
                                System.out.println("Student Added Successfully.");
                            } else {
                                System.out.println("Failed to Add Student.");
                            }

                            break;

                        case 2:

                            System.out.println("\n================ STUDENT LIST ================");

                            List<Student> students = studentService.vielAllStudents();

                            if (students.isEmpty()) {

                                System.out.println("No Students Found.");

                            } else {

                            	System.out.println("-----------------------------------------------------------------------------------------------------------");
                            	System.out.printf("%-5s %-20s %-5s %-15s %-30s %-15s%n",
                            	        "ID", "NAME", "AGE", "COURSE", "EMAIL", "PHONE");
                            	System.out.println("-----------------------------------------------------------------------------------------------------------");

                            	for (Student s : students) {

                            	    System.out.printf("%-5d %-20s %-5d %-15s %-30s %-15s%n",
                            	            s.getId(),
                            	            s.getName(),
                            	            s.getAge(),
                            	            s.getCourse(),
                            	            s.getEmail(),
                            	            s.getPhone());

                            	}

                            	System.out.println("-----------------------------------------------------------------------------------------------------------");

                            }

                            break;

                        case 3:

                            scanner.nextLine();

                            System.out.print("Enter Student ID : ");
                            int id = scanner.nextInt();

                            Student student1 = studentService.searchStudentById(id);

                            if(student1 != null){

                                System.out.println("\n========= STUDENT DETAILS =========");

                                System.out.println("ID      : " + student1.getId());
                                System.out.println("Name    : " + student1.getName());
                                System.out.println("Age     : " + student1.getAge());
                                System.out.println("Course  : " + student1.getCourse());
                                System.out.println("Email   : " + student1.getEmail());
                                System.out.println("Phone   : " + student1.getPhone());

                            }else{

                                System.out.println("Student Not Found.");

                            }

                            break;

                        case 4:

                            scanner.nextLine();

                            System.out.print("Enter Student ID to Update: ");
                            int updateId = scanner.nextInt();
                            scanner.nextLine();

                            Student existingStudent = studentService.searchStudentById(updateId);

                            if (existingStudent == null) {

                                System.out.println("Student Not Found.");
                                break;

                            }

                            System.out.print("Enter New Name: ");
                            String newName = scanner.nextLine();

                            System.out.print("Enter New Age: ");
                            int newAge = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("Enter New Course: ");
                            String newCourse = scanner.nextLine();

                            System.out.print("Enter New Email: ");
                            String newEmail = scanner.nextLine();

                            System.out.print("Enter New Phone: ");
                            String newPhone = scanner.nextLine();

                            Student updatedStudent = new Student(updateId, newName, newAge, newCourse, newEmail, newPhone);

                            if (studentService.updateStudent(updatedStudent)) {

                                System.out.println("Student Updated Successfully.");

                            } else {

                                System.out.println("Failed to Update Student.");

                            }

                            break;

                        case 5:

                            scanner.nextLine();

                            System.out.print("Enter Student ID to Delete: ");
                            int deleteId = scanner.nextInt();

                            Student deleteStudent = studentService.searchStudentById(deleteId);

                            if (deleteStudent == null) {

                                System.out.println("Student Not Found.");
                                break;

                            }

                            System.out.print("Are you sure you want to delete this student? (Y/N): ");
                            scanner.nextLine();
                            String confirm = scanner.nextLine();

                            if (confirm.equalsIgnoreCase("Y")) {

                                if (studentService.deleteStudent(deleteId)) {

                                    System.out.println("Student Deleted Successfully.");

                                } else {

                                    System.out.println("Failed to Delete Student.");

                                }

                            } else {

                                System.out.println("Delete Operation Cancelled.");

                            }

                            break;
                            
                        case 6:

                            scanner.nextLine();

                            System.out.print("Enter Course: ");
                            String searchCourse = scanner.nextLine();

                            List<Student> courseStudents = studentService.searchStudentsByCourse(searchCourse);

                            if (courseStudents.isEmpty()) {

                                System.out.println("No students found for course: " + searchCourse);

                            } else {

                                System.out.println("-----------------------------------------------------------------------------------------------------------");
                                System.out.printf("%-5s %-20s %-5s %-15s %-30s %-15s%n",
                                        "ID", "NAME", "AGE", "COURSE", "EMAIL", "PHONE");
                                System.out.println("-----------------------------------------------------------------------------------------------------------");

                                for (Student s : courseStudents) {

                                    System.out.printf("%-5d %-20s %-5d %-15s %-30s %-15s%n",
                                            s.getId(),
                                            s.getName(),
                                            s.getAge(),
                                            s.getCourse(),
                                            s.getEmail(),
                                            s.getPhone());
                                }

                                System.out.println("-----------------------------------------------------------------------------------------------------------");
                            }

                            break;

                        case 7:
                            System.out.println("Logged Out Successfully.");
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                        }

                        if (studentChoice == 6) {
                            break;
                        }

                    }

                } else {

                    System.out.println("Invalid Email or Password.");

                }

                break;

            // ================= EXIT =================

            case 3:

                System.out.println("Thank You...");
                scanner.close();
                System.exit(0);

                break;

            default:

                System.out.println("Invalid Choice.");

            }

        }

    }

}
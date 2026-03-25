package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.klu.model.Student;
import com.klu.model.Course;
import java.util.Scanner;

@SpringBootApplication
public class SpringcoreStudentApplication {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		try {
			// Get user input
			System.out.println("=== Spring Dependency Injection - Student Information ===\n");
			
			System.out.print("Enter Student ID: ");
			long studentId = scanner.nextLong();
			scanner.nextLine(); // consume newline
			
			System.out.print("Enter Student Name: ");
			String name = scanner.nextLine();
			
			System.out.print("Enter Academic Year: ");
			int year = scanner.nextInt();
			scanner.nextLine();
			
			System.out.print("Enter Email: ");
			String email = scanner.nextLine();
			
			System.out.print("Enter Phone Number: ");
			String phoneNumber = scanner.nextLine();
			
			System.out.print("Enter Course Name: ");
			String courseName = scanner.nextLine();
			
			System.out.print("Enter Course Duration (months): ");
			int duration = scanner.nextInt();
			
			// Create beans with user input
			Course course = new Course(courseName, duration);
			Student student = new Student(studentId, name, year);
			student.setCourse(course);
			student.setEmail(email);
			student.setPhoneNumber(phoneNumber);
			
			// Display student details
			System.out.println("\n=== Student Details ===\n");
			student.display();
			
		} catch (java.util.InputMismatchException e) {
			System.out.println("\n❌ Error: Invalid input! Please enter correct data types.");
			System.out.println("   - Student ID and Year should be numbers");
			System.out.println("   - Duration should be a number");
		} finally {
			scanner.close();
		}
	}

}

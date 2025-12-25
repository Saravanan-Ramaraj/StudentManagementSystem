package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {
	private static List<Student> studentList;
	private static Scanner sc;

	public static void main(String[] args) {
		System.out.println("**********Student Management System*********");

		studentList = new ArrayList<Student>();
		sc = new Scanner(System.in);

		while (true) {
			System.out.println("**********Welcome**********");
			System.out.println("Select an option...........");
			System.out.println("1. Register a Student");
			System.out.println("2. Find Student with StudentId");
			System.out.println("3. List All Student Information");
			System.out.println("4. List Student Information in Sorted Order");
			System.out.println("5. Exit");
			int option = sc.nextInt();

			switch (option) {
			case 1:
				enrollStudent(sc);
				break;
			case 2:
				findStudentById(sc);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;

			default:
				System.out.println("Invalid Option Selected!.... Enter between 1 to 5");
			}
		}
	}

	private static void exit() {
		System.out.println("Good Bye");
		System.exit(0);
	}

	private static void printAllStudentData() {

		if (studentList.size() > 0) {

			System.out.println("-----------------Printing All student Data-----------------");
			for (Student student : studentList) {
				student.printStudentInfo();
			}
			System.out.println("-----------------************************-----------------");
		} else {
			System.err.println("Student List is Empty!!! No Student Record Found!!!");
		}

	}

	private static void findStudentById(Scanner sc2) {

		Student studentFound = null;
		System.out.println("Enter the Student Id");
		String studentId = sc2.next();

		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No Data found!!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}

		studentFound.printStudentInfo();

	}

	private static void enrollStudent(Scanner sc2) {

		System.out.println("Enter the Student Name");
		String studentName = sc2.next();

		System.out.println("Enter the Student Age");
		int studentAge = sc2.nextInt();

		System.out.println("Enter the Student ID");
		String studentId = sc2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);
		while (true) {
			System.out.println("Enter the course to be enrolled!!..... Type Done to exit");
			String courseName = sc2.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;// exit form loop
			}
			newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		Collections.sort(studentList, studentNameComparator);
		//System.out.println(studentList);
		printAllStudentData();

	}

	public static Student findStudentById(String studentId) {

		Student result = null;

		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found!!");
		}

		return result;

	}

}

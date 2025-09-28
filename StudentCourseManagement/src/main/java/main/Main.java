package main;

import dao.StudentDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import model.Student;
import model.Course;
import model.Enrollment;
import util.LoggerUtil;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static StudentDAO studentDAO = new StudentDAO();
    private static CourseDAO courseDAO = new CourseDAO();
    private static EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Display menu and handle user input
        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewStudents();
                    break;
                case "2":
                    viewCourses();
                    break;
                case "3":
                    enrollStudent();
                    break;
                case "4":
                    addStudent();
                    break;
                case "5":
                    addCourse();
                    break;
                case "6":
                    System.out.println("Exiting the application.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("====================================");
        System.out.println("Welcome to the Student Enrollment System");
        System.out.println("1. View Students");
        System.out.println("2. View Courses");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Add New Student");
        System.out.println("5. Add New Course");
        System.out.println("6. Exit");
        System.out.print("Please select an option: ");
    }

    private static void viewStudents() {
        try {
            List<Student> students = studentDAO.getAllStudents();
            System.out.println("\nList of Students:");
            for (Student student : students) {
                System.out.println(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void viewCourses() {
        try {
            List<Course> courses = courseDAO.getAllCourses();
            System.out.println("\nList of Courses:");
            for (Course course : courses) {
                System.out.println(course);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void enrollStudent() {
        try {
            System.out.print("\nEnter Student ID: ");
            int studentId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Course ID: ");
            int courseId = Integer.parseInt(scanner.nextLine());

            Enrollment enrollment = new Enrollment(0, studentId, courseId);
            enrollmentDAO.enrollStudent(enrollment);
            System.out.println("Student successfully enrolled in the course.");
        } catch (SQLException | NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
            LoggerUtil.log("Error enrolling student: " + e.getMessage());
        }
    }

    private static void addStudent() {
        System.out.print("\nEnter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (studentDAO.studentExists(id)) {
		    System.out.println("Student with this ID already exists. Please try again.");
		    return;
		}

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Student Phone: ");
        String phone = scanner.nextLine();

        try {
            Student student = new Student(id, name, email, phone);
            studentDAO.addStudent(student);
            System.out.println("Student added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding student. Please try again.");
            LoggerUtil.log("Error adding student: " + e.getMessage());
        }
    }

    private static void addCourse() {
        System.out.print("\nEnter Course ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Course Duration: ");
        String duration = scanner.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = Double.parseDouble(scanner.nextLine());

        try {
            Course course = new Course(id, name, fee, duration);
            courseDAO.addCourse(course);
            System.out.println("Course added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding course. Please try again.");
            LoggerUtil.log("Error adding course: " + e.getMessage());
        }
    }
}

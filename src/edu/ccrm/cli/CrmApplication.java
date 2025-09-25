// File: src/edu/ccrm/cli/CrmApplication.java
package edu.ccrm.cli;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;
import edu.ccrm.io.BackupService; // <-- 1. IMPORT BackupService
import edu.ccrm.service.CourseService;
import edu.ccrm.service.CourseServiceImpl;
import edu.ccrm.service.EnrollmentService;
import edu.ccrm.service.EnrollmentServiceImpl;
import edu.ccrm.service.StudentService;
import edu.ccrm.service.StudentServiceImpl;
import edu.ccrm.util.DuplicateEnrollmentException;
import edu.ccrm.util.MaxCreditLimitExceededException;

import java.io.IOException; // <-- IMPORT necessary classes for backup
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class CrmApplication {

    // Initialize all services
    private static final StudentService studentService = new StudentServiceImpl();
    private static final CourseService courseService = new CourseServiceImpl();
    private static final EnrollmentService enrollmentService = new EnrollmentServiceImpl();
    private static final BackupService backupService = new BackupService(); // <-- 2. CREATE an instance of BackupService
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-load some data for easy testing
        loadInitialData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: addCourse(); break;
                case 4: viewAllCourses(); break;
                case 5: enrollStudentInCourse(); break;
                case 6: assignGradeToStudent(); break;
                case 7: viewStudentTranscript(); break;
                case 8: backupData(); break; // <-- 4. ADD a case for the new backup option
                case 0: running = false; break;
                default: System.out.println("Invalid choice. Please try again.");
            }
        }
        System.out.println("Exiting CCRM. Goodbye!");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== Campus Course & Records Manager =====");
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Add New Course");
        System.out.println("4. View All Courses");
        System.out.println("5. Enroll Student in Course");
        System.out.println("6. Assign Grade");
        System.out.println("7. View Student Transcript");
        System.out.println("8. Backup Data"); // <-- 3. ADD the new menu option
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    // ... (addStudent, viewAllStudents, addCourse, and other methods remain the same) ...

    /**
     * 5. CREATE a new method to handle the backup logic.
     * This method first creates a dummy file to back up, then calls the service.
     */
    private static void backupData() {
        System.out.println("Creating data backup...");
        // Define which files to back up. First, we need to create a dummy export file.
        String exportDir = "exports";
        String exportFilePath = exportDir + "/enrollments.csv";
        try {
            // Ensure the directory for exported files exists
            Files.createDirectories(Paths.get(exportDir));
            // Create a simple CSV file to act as our data to be backed up
            Files.write(Paths.get(exportFilePath), List.of("studentRegNo,courseCode,grade"));
        } catch (IOException e) {
            System.err.println("Could not create dummy export file for backup.");
            return;
        }

        // Now, call the backup service to perform the backup.
        String backupDir = "backups";
        backupService.createTimestampedBackup(exportDir, backupDir, List.of("enrollments.csv"));
        System.out.println("Backup process complete.");
    }

    private static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Registration Number: ");
        String regNo = scanner.nextLine();
        studentService.addStudent(new Student(id, name, email, regNo));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        System.out.println("\n--- List of All Students ---");
        studentService.getAllStudents().forEach(System.out::println);
    }
    
    private static void addCourse() {
        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine();
        System.out.print("Enter Course Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Credits: ");
        int credits = scanner.nextInt(); scanner.nextLine();
        
        Course course = new Course.CourseBuilder(code, title)
                .credits(credits)
                .semester(Semester.FALL) // Default semester for simplicity
                .build();
        courseService.addCourse(course);
        System.out.println("Course added successfully!");
    }

    private static void viewAllCourses() {
        System.out.println("\n--- List of All Courses ---");
        courseService.getAllCourses().forEach(System.out::println);
    }
    
    private static void enrollStudentInCourse() {
        System.out.print("Enter Student Registration Number: ");
        String regNo = scanner.nextLine();
        Student student = studentService.findStudentByRegNo(regNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();
        Course course = courseService.findCourseByCode(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        try {
            enrollmentService.enrollStudent(student, course);
            System.out.println("Enrollment successful!");
        } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void assignGradeToStudent() {
        System.out.print("Enter Student Registration Number: ");
        String regNo = scanner.nextLine();
        Student student = studentService.findStudentByRegNo(regNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();
        Course course = courseService.findCourseByCode(courseCode);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        
        System.out.print("Enter Grade (S, A, B, C, D, E, F): ");
        String gradeStr = scanner.nextLine().toUpperCase();
        try {
            Grade grade = Grade.valueOf(gradeStr);
            enrollmentService.assignGrade(student, course, grade);
            System.out.println("Grade assigned successfully.");
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid grade entered. Please use S, A, B, C, D, E, or F.");
        }
    }

    private static void viewStudentTranscript() {
        System.out.print("Enter Student Registration Number: ");
        String regNo = scanner.nextLine();
        Student student = studentService.findStudentByRegNo(regNo);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        enrollmentService.printTranscript(student);
    }
    
    private static void loadInitialData() {
        // Add some students
        studentService.addStudent(new Student(1, "Alice Johnson", "alice@example.com", "S001"));
        studentService.addStudent(new Student(2, "Bob Williams", "bob@example.com", "S002"));

        // Add some courses
        courseService.addCourse(new Course.CourseBuilder("CS101", "Intro to Java").credits(3).semester(Semester.FALL).build());
        courseService.addCourse(new Course.CourseBuilder("MA202", "Calculus II").credits(4).semester(Semester.FALL).build());
        System.out.println("Initial data loaded.");
    }
}
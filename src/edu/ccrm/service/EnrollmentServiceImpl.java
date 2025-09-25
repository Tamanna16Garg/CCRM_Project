// File: src/edu/ccrm/service/EnrollmentServiceImpl.java
package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.util.DuplicateEnrollmentException;
import edu.ccrm.util.MaxCreditLimitExceededException;
import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentServiceImpl implements EnrollmentService {
    private static final int MAX_CREDITS_PER_SEMESTER = 18;
    private final DataStore dataStore = DataStore.getInstance();

    @Override
    public void enrollStudent(Student student, Course course)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {

        // Use the READING METHOD `getEnrollments()` to check for duplicates.
        boolean isAlreadyEnrolled = dataStore.getEnrollments().stream()
                .anyMatch(e -> e.getStudent().equals(student) && e.getCourse().equals(course));
        
        if (isAlreadyEnrolled) {
            throw new DuplicateEnrollmentException("Student " + student.getRegNo() + " is already enrolled in course " + course.getCode());
        }

        // Use the READING METHOD again to check credit limits.
        int currentCredits = dataStore.getEnrollments().stream()
                .filter(e -> e.getStudent().equals(student))
                .mapToInt(e -> e.getCourse().getCredits())
                .sum();

        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Cannot enroll. Exceeds max credit limit of " + MAX_CREDITS_PER_SEMESTER);
        }

        // CORRECT: Use the WRITING METHOD `addEnrollment()` to add the new enrollment.
        dataStore.addEnrollment(new Enrollment(student, course));
    }

    @Override
    public void assignGrade(Student student, Course course, Grade grade) {
        dataStore.getEnrollments().stream()
                .filter(e -> e.getStudent().equals(student) && e.getCourse().equals(course))
                .findFirst()
                .ifPresent(enrollment -> enrollment.setGrade(grade));
    }

    @Override
    public void printTranscript(Student student) {
        System.out.println("\n--- Transcript for " + student.getFullName() + " ---");
        System.out.println("Registration No: " + student.getRegNo());
        
        List<Enrollment> studentEnrollments = dataStore.getEnrollments().stream()
            .filter(e -> e.getStudent().equals(student))
            .collect(Collectors.toList());

        if (studentEnrollments.isEmpty()) {
            System.out.println("No courses enrolled.");
            return;
        }

        studentEnrollments.forEach(e -> {
            System.out.println("  - " + e.getCourse().getCode() + ": " + e.getCourse().getTitle() + " | Grade: " + e.getGrade());
        });
        
        double totalPoints = studentEnrollments.stream()
            .filter(e -> e.getGrade().getGradePoint() >= 0)
            .mapToDouble(e -> e.getGrade().getGradePoint() * e.getCourse().getCredits())
            .sum();

        int totalCredits = studentEnrollments.stream()
            .filter(e -> e.getGrade().getGradePoint() >= 0)
            .mapToInt(e -> e.getCourse().getCredits())
            .sum();

        if (totalCredits > 0) {
            double gpa = totalPoints / totalCredits;
            System.out.printf("Cumulative GPA: %.2f\n", gpa);
        } else {
            System.out.println("Cumulative GPA: N/A (No courses graded)");
        }
    }
}
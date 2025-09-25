// File: src/edu/ccrm/domain/Enrollment.java
package edu.ccrm.domain;

import java.time.LocalDate;

/**
 * This class represents the link between a Student and a Course.
 * It holds the grade and the date of enrollment.
 */
public class Enrollment {
    private final Student student;
    private final Course course;
    private Grade grade;
    private final LocalDate enrollmentDate;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = Grade.NOT_GRADED; // Default grade when first enrolled
        this.enrollmentDate = LocalDate.now();
    }

    // Getters and Setters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) { this.grade = grade; }
}

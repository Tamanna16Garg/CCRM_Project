
// File: src/edu/ccrm/domain/Course.java
package edu.ccrm.domain;

import java.util.Objects;

public class Course {
    // ... (fields and constructor are the same)
    private final String code;
    private final String title;
    private final int credits;
    private final Semester semester;
    private Instructor instructor;

    private Course(CourseBuilder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.semester = builder.semester;
        this.instructor = builder.instructor;
    }

    // ... (getters and toString() are the same)
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    @Override
    public String toString() {
        String instructorName = (instructor != null) ? instructor.getFullName() : "Not Assigned";
        return "Course [Code=" + code + ", Title=" + title + ", Credits=" + credits + ", Instructor=" + instructorName + "]";
    }

    // ... (CourseBuilder is the same)
    public static class CourseBuilder {
        private String code;
        private String title;
        private int credits;
        private Semester semester;
        private Instructor instructor;

        public CourseBuilder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public CourseBuilder credits(int credits) {
            this.credits = credits;
            return this;
        }

        public CourseBuilder semester(Semester semester) {
            this.semester = semester;
            return this;
        }
        
        public CourseBuilder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Course build() {
            return new Course(this);
        }
    }

    // --- FIX STARTS HERE ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code); // Equality is based on the course code.
    }

    @Override
    public int hashCode() {
        return Objects.hash(code); // Hash code is based on the course code.
    }
    // --- FIX ENDS HERE ---
}
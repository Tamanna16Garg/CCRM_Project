// File: src/edu/ccrm/domain/Student.java
package edu.ccrm.domain;

import java.util.Objects;

public class Student extends Person {
    private String regNo;

    public Student(int id, String fullName, String email, String regNo) {
        super(id, fullName, email);
        this.regNo = regNo;
    }

    public String getRegNo() { return regNo; }

    @Override
    public String getDetails() {
        return "Student: " + getFullName() + " (Reg No: " + regNo + ")";
    }

    @Override
    public String toString() {
        return getDetails();
    }

    // --- FIX STARTS HERE ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Are they the same object in memory?
        if (o == null || getClass() != o.getClass()) return false; // Are they the same type?
        Student student = (Student) o;
        return Objects.equals(regNo, student.regNo); // Are their registration numbers the same?
    }

    @Override
    public int hashCode() {
        return Objects.hash(regNo); // Generate a hash code based on the registration number.
    }
    // --- FIX ENDS HERE ---
}
// File: src/edu/ccrm/domain/Instructor.java
package edu.ccrm.domain;

public class Instructor extends Person {
    private String staffId;

    public Instructor(int id, String fullName, String email, String staffId) {
        super(id, fullName, email);
        this.staffId = staffId;
    }

    public String getStaffId() {
        return staffId;
    }

    @Override
    public String getDetails() {
        return "Instructor: " + getFullName() + " (Staff ID: " + staffId + ")";
    }
}
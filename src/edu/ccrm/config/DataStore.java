// File: src/edu/ccrm/config/DataStore.java
package edu.ccrm.config;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {
    private static final DataStore instance = new DataStore();

    private final Map<String, Student> students = new HashMap<>();
    private final Map<String, Course> courses = new HashMap<>();
    private final List<Enrollment> enrollments = new ArrayList<>();

    private DataStore() {}

    public static DataStore getInstance() {
        return instance;
    }

    public Map<String, Student> getStudents() {
        return students;
    }

    public Map<String, Course> getCourses() {
        return courses;
    }

    /**
     * ✅ FIX: Defines the getEnrollments() method.
     * This returns a safe COPY of the list for reading data.
     */
    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }

    /**
     * ✅ FIX: Defines the addEnrollment() method.
     * This is the only safe way to add a new enrollment to the master list.
     */
    public void addEnrollment(Enrollment enrollment) {
        if (enrollment != null) {
            this.enrollments.add(enrollment);
        }
    }
}
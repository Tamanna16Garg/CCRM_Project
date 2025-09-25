// File: src/edu/ccrm/service/StudentService.java
package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    Student findStudentByRegNo(String regNo);
    List<Student> getAllStudents();
}
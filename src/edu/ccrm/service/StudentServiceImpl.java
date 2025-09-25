// File: src/edu/ccrm/service/StudentServiceImpl.java
package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    private final DataStore dataStore = DataStore.getInstance();

    @Override
    public void addStudent(Student student) {
        dataStore.getStudents().put(student.getRegNo(), student);
    }

    @Override
    public Student findStudentByRegNo(String regNo) {
        return dataStore.getStudents().get(regNo);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(dataStore.getStudents().values());
    }
}
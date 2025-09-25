// File: src/edu/ccrm/service/CourseService.java
package edu.ccrm.service;

import edu.ccrm.domain.Course;
import java.util.List;

public interface CourseService {
    void addCourse(Course course);
    Course findCourseByCode(String code);
    List<Course> getAllCourses();
}
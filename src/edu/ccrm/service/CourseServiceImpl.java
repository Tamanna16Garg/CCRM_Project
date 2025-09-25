// File: src/edu/ccrm/service/CourseServiceImpl.java
package edu.ccrm.service;

import edu.ccrm.config.DataStore;
import edu.ccrm.domain.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseServiceImpl implements CourseService {
    private final DataStore dataStore = DataStore.getInstance();

    @Override
    public void addCourse(Course course) {
        dataStore.getCourses().put(course.getCode(), course);
    }

    @Override
    public Course findCourseByCode(String code) {
        return dataStore.getCourses().get(code);
    }

    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(dataStore.getCourses().values());
    }
}
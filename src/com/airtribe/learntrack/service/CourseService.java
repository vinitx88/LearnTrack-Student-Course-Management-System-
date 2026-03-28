package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.*;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public void add(Course c) { courses.add(c); }

    public List<Course> listCourses() { return courses; }

    public Course getCourseById(int id) throws EntityNotFoundException {
        return courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        getCourseById(id).setActive(true);
    }
    public void deactivateCourse(int id) throws EntityNotFoundException {
        getCourseById(id).setActive(false);
    }
}
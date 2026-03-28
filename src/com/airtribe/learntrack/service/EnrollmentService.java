package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.util.*;

public class EnrollmentService {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enroll(Enrollment e) { enrollments.add(e); }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId) result.add(e);
        }
        return result;
    }

    public void updateEnrollmentStatus(int studentId, int courseId, EnrollmentStatus status) {
        boolean found = false;
        for (Enrollment e : enrollments) {
            if (e.getStudentId() == studentId && e.getCourseId() == courseId) {
                e.setStatus(status); found = true; break;
            }
        } if (!found) {
            throw new RuntimeException("Enrollment not found for given student and course");
        }
    }
}
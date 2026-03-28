package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    // ================= STUDENT =================
                    case 1:
                        System.out.println("\n--- Student Menu ---");
                        System.out.println("1. Add Student");
                        System.out.println("2. View Students");
                        System.out.println("3. Search Student by ID");
                        System.out.println("4. Deactivate Student");
                        System.out.println("5. Activate Student");

                        int sChoice = sc.nextInt();

                        switch (sChoice) {

                            case 1:
                                System.out.print("First Name: ");
                                String firstName = sc.next();

                                System.out.print("Last Name: ");
                                String lastName = sc.next();

                                System.out.print("Batch: ");
                                String batch = sc.next();

                                Student student = new Student(
                                        IdGenerator.getNextStudentId(),
                                        firstName,
                                        lastName,
                                        batch
                                );

                                studentService.addStudent(student);
                                System.out.println("Student added successfully!");
                                break;

                            case 2:
                                for (Student s : studentService.listStudents()) {
                                    System.out.println(
                                            s.getId() + " - " +
                                                    s.getDisplayName() +
                                                    " | Active: " + s.isActive()
                                    );
                                }
                                break;

                            case 3:
                                System.out.print("Enter Student ID: ");
                                int searchId = sc.nextInt();

                                Student found = studentService.getStudentById(searchId);
                                System.out.println(found.getDisplayName());
                                break;

                            case 4:
                                System.out.print("Enter Student ID: ");
                                int deactId = sc.nextInt();

                                studentService.deactivateStudent(deactId);
                                System.out.println("Student deactivated!");
                                break;

                            case 5:
                                System.out.print("Enter Student ID: ");
                                int actId = sc.nextInt();

                                studentService.activateStudent(actId);
                                System.out.println("Student activated!");
                                break;
                        }
                        break;

                    // ================= COURSE =================
                    case 2:
                        System.out.println("\n--- Course Menu ---");
                        System.out.println("1. Add Course");
                        System.out.println("2. View Courses");
                        System.out.println("3. Activate Course");
                        System.out.println("4. Deactivate Course");

                        int cChoice = sc.nextInt();

                        switch (cChoice) {

                            case 1:
                                System.out.print("Course Name: ");
                                String courseName = sc.next();

                                Course course = new Course(
                                        IdGenerator.getNextCourseId(),
                                        courseName,
                                        "Basic Course",
                                        4,
                                        true
                                );

                                courseService.add(course);
                                System.out.println("Course added successfully!");
                                break;

                            case 2:
                                for (Course c : courseService.listCourses()) {
                                    System.out.println(
                                            c.getId() + " - " +
                                                    c.getCourseName() +
                                                    " | Active: " + c.isActive()
                                    );
                                }
                                break;

                            case 3:
                                System.out.print("Enter Course ID: ");
                                int activateCourseId = sc.nextInt();

                                courseService.activateCourse(activateCourseId);
                                System.out.println("Course activated!");
                                break;

                            case 4:
                                System.out.print("Enter Course ID: ");
                                int deactivateCourseId = sc.nextInt();

                                courseService.deactivateCourse(deactivateCourseId);
                                System.out.println("Course deactivated!");
                                break;
                        }
                        break;

                    // ================= ENROLLMENT =================
                    case 3:
                        System.out.println("\n--- Enrollment Menu ---");
                        System.out.println("1. Enroll Student");
                        System.out.println("2. View Enrollments by Student");
                        System.out.println("3. Update Enrollment Status");

                        int eChoice = sc.nextInt();

                        switch (eChoice) {

                            case 1:
                                System.out.print("Enter Student ID: ");
                                int sid = sc.nextInt();

                                System.out.print("Enter Course ID: ");
                                int cid = sc.nextInt();

                                Enrollment enrollment = new Enrollment(
                                        IdGenerator.getNextEnrollmentId(),
                                        sid,
                                        cid
                                );

                                enrollmentService.enroll(enrollment);
                                System.out.println("Enrollment successful!");
                                break;

                            case 2:
                                System.out.print("Enter Student ID: ");
                                int studentId = sc.nextInt();

                                for (Enrollment e : enrollmentService.getEnrollmentsByStudent(studentId)) {
                                    System.out.println(
                                            "Course ID: " + e.getCourseId() +
                                                    " | Status: " + e.getStatus()
                                    );
                                }
                                break;

                            case 3:
                                System.out.print("Enter Student ID: ");
                                int sId = sc.nextInt();

                                System.out.print("Enter Course ID: ");
                                int cId = sc.nextInt();

                                System.out.println("1. ACTIVE 2. COMPLETED 3. CANCELLED");
                                int statusChoice = sc.nextInt();

                                EnrollmentStatus status;

                                switch (statusChoice) {
                                    case 1:
                                        status = EnrollmentStatus.ACTIVE;
                                        break;
                                    case 2:
                                        status = EnrollmentStatus.COMPLETED;
                                        break;
                                    case 3:
                                        status = EnrollmentStatus.CANCELLED;
                                        break;
                                    default:
                                        status = EnrollmentStatus.ACTIVE;
                                }

                                enrollmentService.updateEnrollmentStatus(sId, cId, status);
                                System.out.println("Status updated!");
                                break;
                        }
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid option!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

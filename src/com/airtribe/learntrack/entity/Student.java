package com.airtribe.learntrack.entity;
import com.airtribe.learntrack.entity.Enrollment;
public class Student extends Person {

    String firstName;
    String lastName;
    String email;

    Person person = new Person(type, active);

    public Student(String firstName, String lastName, String type, Boolean active, Enrollment enrollment) {
        super(type, active);
        Enrollment enrollment1 = enrollment;
    }
}

package com.airtribe.learntrack.entity;
import com.airtribe.learntrack.entity.Enrollment;
public class Student extends Person {

    Person person = new Person(name , type, active);

    public Student(String personName, String type, Boolean active, Enrollment enrollment) {
        super(personName, type, active);
        Enrollment enrollment1 = enrollment;
    }
}

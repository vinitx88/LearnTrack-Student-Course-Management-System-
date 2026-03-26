package com.airtribe.learntrack.entity;

public class Person {
    String name;
    String type;
    Boolean active;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Person(String personName, String type, Boolean active) {
        setName(personName);
        setType(type);
        setActive(active);
    }

}

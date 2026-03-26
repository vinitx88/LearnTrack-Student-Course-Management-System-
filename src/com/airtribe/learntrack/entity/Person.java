package com.airtribe.learntrack.entity;

public class Person {
    String type;
    Boolean active;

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

    public Person(String type, Boolean active) {
        setType(type);
        setActive(active);
    }

}

package com.schoolmanagement1.model;

public class Teacher extends Person {

    private String subject;

    public Teacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }

    @Override
    public String getDetails() {
        return String.format(
                "Teacher Name: %s, Subject: %s",
                getName(),
                subject
        );
    }
}

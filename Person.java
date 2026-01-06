package com.schoolmanagement1.model;

public abstract class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // abstract method
    public abstract String getDetails();
}

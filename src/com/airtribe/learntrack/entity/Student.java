package com.airtribe.learntrack.entity;

/**
 * Student extends Person (inheritance) and overrides getDisplayName()
 * (method overriding / polymorphism). Also demonstrates constructor overloading:
 * one constructor takes an email, the other defaults it.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    // Full constructor
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    // Overloaded constructor - no email supplied at signup time
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, "N/A", batch);
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch: " + batch + ")";
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name=" + getDisplayName() +
                ", email=" + email + ", active=" + active + "}";
    }
}

package com.airtribe.learntrack.entity;

/**
 * Base class for anyone in the system who has an identity: a Student or a Trainer.
 * Demonstrates encapsulation (private-ish via protected + getters/setters)
 * and provides a hook (getDisplayName) for polymorphism in subclasses.
 */
public class Person {

    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    public Person() {
    }

    public Person(int id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Subclasses override this to change how a person's name is displayed
     * (this is the "simple polymorphism" the brief asks for).
     */
    public String getDisplayName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name=" + getDisplayName() + ", email=" + email + "}";
    }
}

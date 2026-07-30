package com.airtribe.learntrack.entity;

/**
 * Not used heavily in the menu flows, but included to show Person's
 * inheritance hierarchy isn't a one-off - it's reusable for another role.
 */
public class Trainer extends Person {

    private String specialization;

    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Trainer - " + specialization + "]";
    }
}

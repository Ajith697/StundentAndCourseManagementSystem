package com.airtribe.learntrack.entity;

/**
 * Trainer demonstrates inheritance from Person without being part of the main flow.
 * Included to show the inheritance hierarchy: Person <- Student, Person <- Trainer.
 */
public class Trainer extends Person {

    private String specialization;

    public Trainer() {
        super();
    }

    public Trainer(int id, String firstName, String lastName, String email, String specialization) {
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Trainer - " + specialization + "]";
    }

    @Override
    public String toString() {
        return super.toString() + " | Specialization: " + specialization;
    }
}

package com.airtribe.meditrack.entity;

public class Doctor extends Person implements Cloneable {
    private static final long serialVersionUID = 1L;

    private String specialization;
    private double consultationFee;
    private boolean available;

    public Doctor(String id, String name, String email, String phone,
            String specialization, double consultationFee) {
        super(id, name, email, phone);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.available = true;
    }

    public Doctor(Doctor other) {
        super(other);
        this.specialization = other.specialization;
        this.consultationFee = other.consultationFee;
        this.available = other.available;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public boolean matches(String query) {
        if (query == null || query.isBlank())
            return true;
        return super.matches(query) || contains(specialization, query.trim().toLowerCase());
    }

    @Override
    public Doctor clone() {
        try {
            return (Doctor) super.clone();
        } catch (CloneNotSupportedException e) {
            return new Doctor(this);
        }
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + specialization +
                " | Rs." + String.format("%.2f", consultationFee) +
                " | " + (available ? "Available" : "Unavailable");
    }
}
package com.airtribe.meditrack.entity;

public class Patient extends Person implements Cloneable {
    private static final long serialVersionUID = 1L;

    private int age;
    private String gender;
    private String bloodGroup;
    private boolean hasInsurance;

    public Patient(String id, String name, String email, String phone,
            int age, String gender, String bloodGroup, boolean hasInsurance) {
        super(id, name, email, phone);
        this.age = age;
        this.gender = gender;
        this.bloodGroup = bloodGroup;
        this.hasInsurance = hasInsurance;
    }

    public Patient(Patient other) {
        super(other);
        this.age = other.age;
        this.gender = other.gender;
        this.bloodGroup = other.bloodGroup;
        this.hasInsurance = other.hasInsurance;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public boolean hasInsurance() {
        return hasInsurance;
    }

    public void setHasInsurance(boolean hasInsurance) {
        this.hasInsurance = hasInsurance;
    }

    @Override
    public boolean matches(String query) {
        if (query == null || query.isBlank())
            return true;
        return super.matches(query) || contains(bloodGroup, query.trim().toLowerCase());
    }

    @Override
    public Patient clone() {
        try {
            return (Patient) super.clone();
        } catch (CloneNotSupportedException e) {
            return new Patient(this);
        }
    }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | Age " + age + " | " + gender +
                " | Blood " + bloodGroup + " | " + (hasInsurance ? "Insured" : "No insurance");
    }
}
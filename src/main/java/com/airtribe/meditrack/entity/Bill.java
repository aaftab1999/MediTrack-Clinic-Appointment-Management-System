package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;
import java.io.Serializable;

public class Bill implements Payable, Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private double baseAmount;
    private double discountRate;
    private boolean paid;

    public Bill(String id, String appointmentId, String patientId, String doctorId,
            double baseAmount, double discountRate) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.baseAmount = Math.max(0, baseAmount);
        this.discountRate = Math.max(0, Math.min(1, discountRate));
        this.paid = false;
    }

    public String getId() {
        return id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    public boolean isPaid() {
        return paid;
    }

    public void pay() {
        this.paid = true;
    }

    public double getDiscountAmount() {
        return baseAmount * discountRate;
    }

    @Override
    public double calculateTax() {
        return (baseAmount - getDiscountAmount()) * Constants.TAX_RATE;
    }

    @Override
    public double calculateTotal() {
        return baseAmount - getDiscountAmount() + calculateTax();
    }

    @Override
    public String toString() {
        return id + " | Appointment " + appointmentId + " | Patient " + patientId +
                " | Doctor " + doctorId + " | Base Rs." + String.format("%.2f", baseAmount) +
                " | Discount Rs." + String.format("%.2f", getDiscountAmount()) +
                " | Tax Rs." + String.format("%.2f", calculateTax()) +
                " | Total Rs." + String.format("%.2f", calculateTotal()) +
                " | " + (paid ? "PAID" : "UNPAID");
    }
}
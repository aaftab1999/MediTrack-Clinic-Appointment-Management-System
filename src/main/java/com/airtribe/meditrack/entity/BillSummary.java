package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.util.Objects;

public final class BillSummary implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String appointmentId;
    private final String patientId;
    private final String doctorId;
    private final double totalAmount;
    private final String status;

    public BillSummary(String appointmentId, String patientId, String doctorId,
            double totalAmount, String status) {
        this.appointmentId = Objects.requireNonNull(appointmentId);
        this.patientId = Objects.requireNonNull(patientId);
        this.doctorId = Objects.requireNonNull(doctorId);
        this.totalAmount = totalAmount;
        this.status = Objects.requireNonNull(status);
    }

    public static BillSummary fromBill(Bill bill, String status) {
        Objects.requireNonNull(bill);
        return new BillSummary(bill.getAppointmentId(), bill.getPatientId(),
                bill.getDoctorId(), bill.calculateTotal(), status);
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

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Appointment " + appointmentId + " | Patient " + patientId +
                " | Doctor " + doctorId + " | Total Rs." +
                String.format("%.2f", totalAmount) + " | " + status;
    }
}
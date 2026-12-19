package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Appointment implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    public enum Status {
        SCHEDULED, COMPLETED, CANCELLED
    }

    private String id;
    private String patientId;
    private String doctorId;
    private LocalDateTime dateTime;
    private String reason;
    private Status status;
    private double fee;

    public Appointment(String id, String patientId, String doctorId,
            LocalDateTime dateTime, String reason, double fee) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.dateTime = dateTime;
        this.reason = reason;
        this.fee = fee;
        this.status = Status.SCHEDULED;
    }

    public Appointment(Appointment other) {
        this(other.id, other.patientId, other.doctorId, other.dateTime, other.reason, other.fee);
        this.status = other.status;
    }

    public String getId() {
        return id;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getReason() {
        return reason;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getFee() {
        return fee;
    }

    public boolean isActive() {
        return status == Status.SCHEDULED;
    }

    public void cancel() {
        if (status == Status.SCHEDULED)
            status = Status.CANCELLED;
    }

    public void complete() {
        if (status == Status.SCHEDULED)
            status = Status.COMPLETED;
    }

    @Override
    public Appointment clone() {
        try {
            return (Appointment) super.clone();
        } catch (CloneNotSupportedException e) {
            return new Appointment(this);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Appointment))
            return false;
        return Objects.equals(id, ((Appointment) obj).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + " | Patient " + patientId + " | Doctor " + doctorId +
                " | " + dateTime + " | " + status + " | " + reason +
                " | Rs." + String.format("%.2f", fee);
    }
}
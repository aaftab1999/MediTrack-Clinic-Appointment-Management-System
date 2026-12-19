package com.airtribe.meditrack.constants;

public final class Constants {
    private Constants() {
    }

    public static final String DATE_PATTERN = "yyyy-MM-dd";
    public static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm";
    public static final int CLINIC_OPEN_HOUR = 9;
    public static final int CLINIC_CLOSE_HOUR = 17;
    public static final int MAX_APPOINTMENTS_PER_DOCTOR_PER_DAY = 10;
    public static final double TAX_RATE = 0.05;
    public static final double INSURANCE_DISCOUNT_RATE = 0.10;
    public static final String DATA_DIR = "data";
    public static final String CSV_DOCTORS = DATA_DIR + "/doctors.csv";
    public static final String CSV_PATIENTS = DATA_DIR + "/patients.csv";
    public static final String CSV_APPOINTMENTS = DATA_DIR + "/appointments.csv";
    public static final String CSV_BILLS = DATA_DIR + "/bills.csv";
}
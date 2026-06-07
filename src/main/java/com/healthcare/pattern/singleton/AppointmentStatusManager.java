package com.healthcare.pattern.singleton;

public class AppointmentStatusManager {

    private static AppointmentStatusManager instance;

    private AppointmentStatusManager() {
    }

    public static synchronized AppointmentStatusManager getInstance() {

        if (instance == null) {
            instance = new AppointmentStatusManager();
        }

        return instance;
    }

    public String getDefaultStatus() {
        return "BOOKED";
    }

    public String getCancelledStatus() {
        return "CANCELLED";
    }

    public String getCompletedStatus() {
        return "COMPLETED";
    }
}
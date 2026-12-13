package com.noam.beutystyle.models;


public class Appointment {
    private String appointmentId;
    private String userId;
    private String userName;      // נשמר גם כאן לנוחות תצוגה ביומן המנהלת

    private String treatmentId;
    private String treatmentName;
    private String date;          // פורמט מומלץ: "YYYY-MM-DD" (למיון קל)
    private String startTime;     // פורמט מומלץ: "HH:mm" (למשל "14:30")
    private int durationMinutes;
    private String status;        // "SCHEDULED", "COMPLETED", "CANCELLED"

    public Appointment() {
    }

    public Appointment(String appointmentId, String userId, String userName, String treatmentId, String treatmentName, String date, String startTime, int durationMinutes, String status) {
        this.appointmentId = appointmentId;
        this.userId = userId;
        this.userName = userName;
        this.treatmentId = treatmentId;
        this.treatmentName = treatmentName;
        this.date = date;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }



    public String getTreatmentId() { return treatmentId; }
    public void setTreatmentId(String treatmentId) { this.treatmentId = treatmentId; }

    public String getTreatmentName() { return treatmentName; }
    public void setTreatmentName(String treatmentName) { this.treatmentName = treatmentName; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId='" + appointmentId + '\'' +
                ", userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", treatmentId='" + treatmentId + '\'' +
                ", treatmentName='" + treatmentName + '\'' +
                ", date='" + date + '\'' +
                ", startTime='" + startTime + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", status='" + status + '\'' +
                '}';
    }
}
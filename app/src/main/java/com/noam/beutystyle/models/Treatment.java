package com.noam.beutystyle.models;



public class Treatment {
    private String treatmentId;
    private String name;
    private String description;
    private double price;
    private int durationMinutes; // משך הטיפול בדקות (למשל: 45, 60)
    private String category;     // קטגוריה: מניקור, פנים, שיער וכו'

    public Treatment() {
    }

    public Treatment(String treatmentId, String name, String description, double price, int durationMinutes, String category) {
        this.treatmentId = treatmentId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.category = category;
    }

    // Getters and Setters
    public String getTreatmentId() { return treatmentId; }
    public void setTreatmentId(String treatmentId) { this.treatmentId = treatmentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() {
        return "Treatment{" +
                "treatmentId='" + treatmentId + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", durationMinutes=" + durationMinutes +
                ", category='" + category + '\'' +
                '}';
    }
}
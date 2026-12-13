package com.noam.beutystyle.models;



public class Promotion {
    private String promotionId;
    private String title;
    private String description;
    private int discountPercentage; // אחוז הנחה (למשל: 20)
    private String expirationDate;  // פורמט: "YYYY-MM-DD"
    private String relatedTreatmentId; // אופציונלי: קישור לטיפול ספציפי

    public Promotion() {
    }

    public Promotion(String promotionId, String title, String description, int discountPercentage, String expirationDate, String relatedTreatmentId) {
        this.promotionId = promotionId;
        this.title = title;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.expirationDate = expirationDate;
        this.relatedTreatmentId = relatedTreatmentId;
    }

    // Getters and Setters
    public String getPromotionId() { return promotionId; }
    public void setPromotionId(String promotionId) { this.promotionId = promotionId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(int discountPercentage) { this.discountPercentage = discountPercentage; }

    public String getExpirationDate() { return expirationDate; }
    public void setExpirationDate(String expirationDate) { this.expirationDate = expirationDate; }

    public String getRelatedTreatmentId() { return relatedTreatmentId; }
    public void setRelatedTreatmentId(String relatedTreatmentId) { this.relatedTreatmentId = relatedTreatmentId; }

    @Override
    public String toString() {
        return "Promotion{" +
                "promotionId='" + promotionId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", discountPercentage=" + discountPercentage +
                ", expirationDate='" + expirationDate + '\'' +
                ", relatedTreatmentId='" + relatedTreatmentId + '\'' +
                '}';
    }
}
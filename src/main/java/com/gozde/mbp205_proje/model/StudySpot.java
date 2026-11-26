package com.gozde.mbp205_proje.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "study_spots")
public class StudySpot { @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

    private String cafeName;
    private String district;
    private String powerWifiStatus;
    private int rating;
    private String note;

    public StudySpot() {
    }

    public StudySpot(String cafeName, String district, String powerWifiStatus, int rating, String note) {
        this.cafeName = cafeName;
        this.district = district;
        this.powerWifiStatus = powerWifiStatus;
        this.rating = rating;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCafeName() {
        return cafeName;
    }

    public void setCafeName(String cafeName) {
        this.cafeName = cafeName;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getPowerWifiStatus() {
        return powerWifiStatus;
    }

    public void setPowerWifiStatus(String powerWifiStatus) {
        this.powerWifiStatus = powerWifiStatus;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
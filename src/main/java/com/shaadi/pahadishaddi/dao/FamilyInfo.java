package com.shaadi.pahadishaddi.dao;

import lombok.Data;


public class FamilyInfo {
    String familyType;
    String familyStatus;
    String familyIncome;
    String fatherOccupation;
    String motherOccupation;
    String brotherCount;
    String sisterCount;
    String brotherMarriedCount;
    String sisterMarriedCount;
    String familyOrigin;
    String familyLocation;
    String familyValues;

    public String getFamilyType() {
        return familyType;
    }

    public void setFamilyType(String familyType) {
        this.familyType = familyType;
    }

    public String getFamilyStatus() {
        return familyStatus;
    }

    public void setFamilyStatus(String familyStatus) {
        this.familyStatus = familyStatus;
    }

    public String getFamilyIncome() {
        return familyIncome;
    }

    public void setFamilyIncome(String familyIncome) {
        this.familyIncome = familyIncome;
    }

    public String getFatherOccupation() {
        return fatherOccupation;
    }

    public void setFatherOccupation(String fatherOccupation) {
        this.fatherOccupation = fatherOccupation;
    }

    public String getMotherOccupation() {
        return motherOccupation;
    }

    public void setMotherOccupation(String motherOccupation) {
        this.motherOccupation = motherOccupation;
    }

    public String getBrotherCount() {
        return brotherCount;
    }

    public void setBrotherCount(String brotherCount) {
        this.brotherCount = brotherCount;
    }

    public String getSisterCount() {
        return sisterCount;
    }

    public void setSisterCount(String sisterCount) {
        this.sisterCount = sisterCount;
    }

    public String getBrotherMarriedCount() {
        return brotherMarriedCount;
    }

    public void setBrotherMarriedCount(String brotherMarriedCount) {
        this.brotherMarriedCount = brotherMarriedCount;
    }

    public String getSisterMarriedCount() {
        return sisterMarriedCount;
    }

    public void setSisterMarriedCount(String sisterMarriedCount) {
        this.sisterMarriedCount = sisterMarriedCount;
    }

    public String getFamilyOrigin() {
        return familyOrigin;
    }

    public void setFamilyOrigin(String familyOrigin) {
        this.familyOrigin = familyOrigin;
    }

    public String getFamilyLocation() {
        return familyLocation;
    }

    public void setFamilyLocation(String familyLocation) {
        this.familyLocation = familyLocation;
    }

    public String getFamilyValues() {
        return familyValues;
    }

    public void setFamilyValues(String familyValues) {
        this.familyValues = familyValues;
    }
}

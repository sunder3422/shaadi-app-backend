package com.shaadi.pahadishaddi.dao;

import lombok.Data;

import java.util.List;


public class PartnerPreferences {
    String ageFrom;
    String ageTo;
    String heightFrom;
    String heightTo;
    String religion;
    String maritalStatus;
    List<String> locationPreferences;

    public String getAgeFrom() {
        return ageFrom;
    }

    public void setAgeFrom(String ageFrom) {
        this.ageFrom = ageFrom;
    }

    public String getAgeTo() {
        return ageTo;
    }

    public void setAgeTo(String ageTo) {
        this.ageTo = ageTo;
    }

    public String getHeightFrom() {
        return heightFrom;
    }

    public void setHeightFrom(String heightFrom) {
        this.heightFrom = heightFrom;
    }

    public String getHeightTo() {
        return heightTo;
    }

    public void setHeightTo(String heightTo) {
        this.heightTo = heightTo;
    }

    public String getReligion() {
        return religion;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public List<String> getLocationPreferences() {
        return locationPreferences;
    }

    public void setLocationPreferences(List<String> locationPreferences) {
        this.locationPreferences = locationPreferences;
    }
}

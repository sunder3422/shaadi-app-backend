package com.shaadi.pahadishaddi.dao;

import lombok.Data;


public class Userdata {
    String userId;
    PersonalDetail personalDetail;
    ReligiousInfo religiousInfo;
    EducationInfo educationInfo;
    JobDetails jobDetails;
    LocationInfo locationInfo;
    FamilyInfo familyInfo;
    LifestyleInfo lifestyleInfo;
    PartnerPreferences partnerPreferences;
    AccountStatus accountStatus;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public PersonalDetail getPersonalDetail() {
        return personalDetail;
    }

    public void setPersonalDetail(PersonalDetail personalDetail) {
        this.personalDetail = personalDetail;
    }

    public ReligiousInfo getReligiousInfo() {
        return religiousInfo;
    }

    public void setReligiousInfo(ReligiousInfo religiousInfo) {
        this.religiousInfo = religiousInfo;
    }

    public EducationInfo getEducationInfo() {
        return educationInfo;
    }

    public void setEducationInfo(EducationInfo educationInfo) {
        this.educationInfo = educationInfo;
    }

    public JobDetails getJobDetails() {
        return jobDetails;
    }

    public void setJobDetails(JobDetails jobDetails) {
        this.jobDetails = jobDetails;
    }

    public LocationInfo getLocationInfo() {
        return locationInfo;
    }

    public void setLocationInfo(LocationInfo locationInfo) {
        this.locationInfo = locationInfo;
    }

    public FamilyInfo getFamilyInfo() {
        return familyInfo;
    }

    public void setFamilyInfo(FamilyInfo familyInfo) {
        this.familyInfo = familyInfo;
    }

    public LifestyleInfo getLifestyleInfo() {
        return lifestyleInfo;
    }

    public void setLifestyleInfo(LifestyleInfo lifestyleInfo) {
        this.lifestyleInfo = lifestyleInfo;
    }

    public PartnerPreferences getPartnerPreferences() {
        return partnerPreferences;
    }

    public void setPartnerPreferences(PartnerPreferences partnerPreferences) {
        this.partnerPreferences = partnerPreferences;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }
}

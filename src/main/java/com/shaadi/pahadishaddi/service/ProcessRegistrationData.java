package com.shaadi.pahadishaddi.service;

import com.shaadi.pahadishaddi.dao.*;
import com.shaadi.pahadishaddi.mongo.MongoService;
import com.shaadi.pahadishaddi.request.RegistrationRequest;
import com.shaadi.pahadishaddi.response.RegistrationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ProcessRegistrationData {

    @Autowired
    MongoService mongoService;
    public String getRegistrationData(RegistrationRequest requestdata)
    {
        UserResponse userResponse= new UserResponse();
        Userdata userdata = new Userdata();
        PersonalDetail personalDetail= new PersonalDetail();
        LocationInfo locationInfo= new LocationInfo();
        String fullName= requestdata.getFirstname()+" "+requestdata.getLastname();
        personalDetail.setFullName(fullName);
        personalDetail.setGender(requestdata.getGender());
        LocalDate date= LocalDate.parse(requestdata.getDateofbirth());
        personalDetail.setDateOfBirth(date);
        personalDetail.setMaritalStatus(requestdata.getMaritialstatus());
        personalDetail.setHeightCm(requestdata.getHeight());
        personalDetail.setEmail(requestdata.getEmail());
        personalDetail.setPhone(requestdata.getPhone());
        locationInfo.setCity(requestdata.getCity());
        locationInfo.setState(requestdata.getState());
        userdata.setPersonalDetail(personalDetail);
        userdata.setLocationInfo(locationInfo);
        //set other fields for update
        userdata.setAccountStatus(new AccountStatus());
        userdata.setEducationInfo(new EducationInfo());
        userdata.setJobDetails(new JobDetails());
        userdata.setLifestyleInfo(new LifestyleInfo());
        userdata.setReligiousInfo(new ReligiousInfo());
        userdata.setFamilyInfo(new FamilyInfo());
        //end
        userResponse.setUserData(userdata);

        return  mongoService.registerUser(userResponse);

    }
}

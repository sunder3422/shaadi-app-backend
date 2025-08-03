package com.shaadi.pahadishaddi.dao;

import lombok.Data;


public class UserResponse {
    Userdata userData;

    public Userdata getUserData() {
        return userData;
    }

    public void setUserData(Userdata userData) {
        this.userData = userData;
    }
}

package com.shaadi.pahadishaddi.controller;

import com.shaadi.pahadishaddi.request.UserRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaincontrollerTest {

    @Test
    void myTest()
    {
        UserRequest request = new UserRequest();
        request.setId("12345");
        System.out.println(request.getId());}


}
package com.shaadi.pahadishaddi.controller;

import com.shaadi.pahadishaddi.dao.UserResponse;
import com.shaadi.pahadishaddi.dao.Userdata;
import com.shaadi.pahadishaddi.mongo.MongoService;
import com.shaadi.pahadishaddi.request.RegistrationRequest;
import com.shaadi.pahadishaddi.response.RegistrationResponse;
import com.shaadi.pahadishaddi.service.ProcessRegistrationData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping
@RestController
@CrossOrigin(origins = "*")
public class Maincontroller {

    @GetMapping("/")
    public String index() {
        return "Welcome to Pahadi Shaddi";
    }

    @Autowired
    MongoService mongoService;

    @Autowired
    ProcessRegistrationData processRegistrationData;
    @GetMapping("/getuserwithid")
    public ResponseEntity<Userdata> getuserbyId(@RequestParam String userId)
    {
        UserResponse userResponse= mongoService.getUserDetail(userId);
        return ResponseEntity.ok(userResponse.getUserData());
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<UserResponse>> getuserbyId()
    {
        List<UserResponse> userResponse= mongoService.getAllusers();
        System.out.println(userResponse);
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/registeruser")
    public ResponseEntity<RegistrationResponse> registeruser(@RequestBody RegistrationRequest request)
    {
        String response= processRegistrationData.getRegistrationData(request);
        RegistrationResponse registrationResponse= new RegistrationResponse();
        registrationResponse.setMessage(response);
        return ResponseEntity.ok(registrationResponse);
    }

}

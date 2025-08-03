package com.shaadi.pahadishaddi.mongo;

import com.shaadi.pahadishaddi.dao.UserResponse;
import com.shaadi.pahadishaddi.dao.Userdata;
import com.shaadi.pahadishaddi.request.UserRequest;
import com.shaadi.pahadishaddi.response.RegistrationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MongoService {

    @Autowired
    MongoTemplate mongoTemplate;

    @Value("${profile_collection}")
    String profileCollection;

    public UserResponse getUserDetail(String userId)
    {
        UserResponse userResponse= mongoTemplate.findOne(getUser(userId),UserResponse.class,profileCollection);
        return userResponse;
    }

    public List<UserResponse> getAllusers()
    {
        Query query= new Query();
        List<UserResponse> userResponse= mongoTemplate.find(query,UserResponse.class,profileCollection);
        return userResponse;
    }

    public String registerUser(UserResponse userResponse)
    {
        try {
            UserResponse userResponse1 = mongoTemplate.insert(userResponse, profileCollection);
            if(userResponse1!=null)
                return "Success";
            else
                return "Failed";
        }
        catch (Exception ex)
        {
            return "Error";
        }
    }


     public Query getUser(String id)
    {
        Query query= new Query();
        query.addCriteria(Criteria.where("userData.userId").is(id));
        System.out.println(query);
        return query;
    }




}

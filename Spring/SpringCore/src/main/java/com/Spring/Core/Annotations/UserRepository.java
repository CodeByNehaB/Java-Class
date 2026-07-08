package com.Spring.Core.Annotations;


import org.springframework.stereotype.Repository;

@Repository   //Dao layer annotations
public class UserRepository {
    public String getUserData(){
        return "User data from Database";
    }
}

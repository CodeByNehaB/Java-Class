package com.Spring.Core.Annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;


@Service // service layer
public class UserService {


    @Autowired    // dependency injection
    private UserRepository userRepository;


    @Autowired
    private User user;


    @Value("${app.version:1.0}")
    private String version;

    public void printUser(){
        System.out.println(user.getId() +" " + user.getName());
        System.out.println(userRepository.getUserData());
        System.out.println("Version: " + version);
    }

    @PostConstruct  // called after bean init
    public void init(){
        System.out.println("User Service Initialized");
    }

    @PreDestroy // called before bean destroy
    public void destroy(){
        System.out.println("User service destroy");
    }


}

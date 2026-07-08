package com.Spring.Aop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {

    // create object of another class
    @Autowired
    private UserService service;

    @GetMapping("/{id}")
    public  String getUser(@PathVariable int id){
        return service.getUserId(id);
    }
}

package com.springcore.javaConfig;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration  // used for configuration to bean
@ComponentScan(basePackages = "com.springcore.javaConfig")

public class JavaConfig {
   // it is return object of bean class
    @Bean
    public Student getStudent(){

        //creating  a student object
        Student student = new Student();
        return student;
    }
}

package com.Spring.Core.Annotations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Component // marks as a spring bean
@Configuration // marks this is configuration class
@ComponentScan   // scan for  components
public class Config {

    @Bean // define a bean
    public String appName(){
        return "Spring Annotations demo";
    }
}

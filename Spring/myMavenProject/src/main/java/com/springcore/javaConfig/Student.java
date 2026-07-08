package com.springcore.javaConfig;


import org.springframework.stereotype.Component;

//@Component("student") // it will create bean  and give name of the bean

public class Student {
   public void study(){
       System.out.println("Need to read book");
   }
}


//ioc - inversion of control
//DI - dependency injection

/*Spring architecture  modules -
spring core - core, beans, context, spEL expression
Aop - aspect -oriented programming -messing, instrumentation's
data access - jbdc , ORM
web mvc - websockets, servlet
 */

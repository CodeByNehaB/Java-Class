package com.Spring.Core.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class FirstProgram implements InitializingBean, DisposableBean {


    public void afterPropertiesSet() throws Exception{
        System.out.println("Bean first program has been initantiated");
    }

    public  void destroy() throws Exception{
        System.out.println("Bean first program has been destroy");

    }
}

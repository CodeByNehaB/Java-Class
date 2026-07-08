package com.Spring.jdbc;

import com.Spring.jdbc.dao.ManagerDao;
import com.Spring.jdbc.entities.Manager;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        System.out.println( "My program Started ......!" );
        ApplicationContext context = new ClassPathXmlApplicationContext("managerConfig.xml");
        ManagerDao dao = context.getBean("managerDao", ManagerDao.class);


        //insert data
    /*    Manager manager = new Manager();
        manager.setId(5);
        manager.setName("Mr.Sahil");
        manager.setSalary(50000.00);

         int result = dao.insert(manager);
        System.out.println("Manager added" + result);
*/
        //update data
        Manager manager = new Manager();
        manager.setName("Ms.Shalini");
        manager.setSalary(55000.00);
        manager.setId(4);

        int result1 = dao.update(manager);
        System.out.println(result1);


        int result2 = dao.delete(1);
        System.out.println(result2);
    }
}

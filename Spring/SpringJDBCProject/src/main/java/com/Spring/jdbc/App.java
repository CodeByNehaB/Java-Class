package com.Spring.jdbc;

import com.Spring.jdbc.dao.StudentDao;
import com.Spring.jdbc.entities.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;


/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        System.out.println( "My program Started ......!" );
        //spring jdbc => jdbc template

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
       //JdbcTemplate template  = context.getBean("jdbcTemplate", JdbcTemplate.class);


       //insert query

        /*String query = "insert into Student(id, name, city) value(?,?,?)";

        //fire query
        int result = template.update(query, 102, "Mita", "Bangalore");
        int result1 = template.update(query, 105, "Shalini", "Nagpur");

      //  System.out.println("number of query inserted: " + result);
        System.out.println("number of query inserted: "+ result1);
*/

     StudentDao studentDao =   context.getBean("studentDao", StudentDao.class);

      /* Student student = new Student();
        student.setId(109);
        student.setName("Rohan");
        student.setCity("Mumbai");

        int result = studentDao.insert(student);
        System.out.println("Student added" + result);



        //update query

       Student student1 = new Student();
        student1.setId(102);
        student1.setName("Mohan");
        student1.setCity("Mumbai");
       int result1 =  studentDao.change(student1);
        System.out.println("number of row change" + result1);

   //delete query
        int result3 = studentDao.delete(109);
        System.out.println(result3);

    */
        //select qury
        Student student = studentDao.getStudent(101);
        System.out.println(student);

       List<Student> students = studentDao.getAllStudents();
        for(Student s: students) System.out.println(s);









    }
}

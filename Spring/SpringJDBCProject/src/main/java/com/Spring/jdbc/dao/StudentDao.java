package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Student;

import java.util.List;

public interface StudentDao {
    public int insert(Student student);  // insert query for add data in table

  public int change(Student student);

   public int delete(int studentId );

   // for print single data from table


    public Student getStudent(int studentId);

    public List<Student> getAllStudents();
}

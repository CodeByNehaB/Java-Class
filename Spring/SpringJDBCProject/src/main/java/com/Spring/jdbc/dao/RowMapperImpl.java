package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Student;
import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;


public class RowMapperImpl implements RowMapper<Student> {


    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        // create object of student class

        Student student = new Student();
        student.setId(rs.getInt(1)); // column number
        student.setName(rs.getString(2));
        student.setCity(rs.getString(3));

        return  student;
    }
}

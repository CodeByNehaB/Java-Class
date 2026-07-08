package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class StudentDaoImpl implements StudentDao{


    private JdbcTemplate jdbcTemplate; // create getter and setter for it

    public int insert(Student student){
        String query = "insert into Student(id, name, city) value(?,?,?)";
        int r = this.jdbcTemplate.update(query,student.getId(), student.getName(), student.getCity());
        return  r;
    }


    public int change(Student student){
        String query = "update student set Name=?, city=? where id = ?";
        int r = this.jdbcTemplate.update(query, student.getName(), student.getCity(), student.getId());
       return r;
    }

    public int delete(int studentId){
        String query = "delete from Student where id=?";
        int r = this.jdbcTemplate.update(query, studentId);
        return r;
    }


    public Student getStudent(int studentId) {
        String query = "select * from Student where Id = ?";
        RowMapper<Student> rowMapper = new RowMapperImpl();
        Student student = this.jdbcTemplate.queryForObject(query,rowMapper, studentId );
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        String query = "select * from Student";
        List<Student> students = this.jdbcTemplate.query(query, new RowMapperImpl());



        return students;
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}

package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Manager;
import org.springframework.jdbc.core.JdbcTemplate;

public class ManagerDaoImpl implements  ManagerDao{

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insert(Manager manager){
        String query = "Insert into Manager(id, Name, salary) values(?,?,?)";
        int r =  this.jdbcTemplate.update(query, manager.getId(),manager.getName(),manager.getSalary());
        return r;
    }

    @Override
    public int update(Manager manager) {
        String query = "update Manager set name =? , salary = ? where id =?";
        int r = this.jdbcTemplate.update(query, manager.getName(), manager.getSalary(), manager.getId());
        return  r;
    }

    @Override
    public int delete(int id) {
        String query = "delete from Manager where id = ?";
        int r = this.jdbcTemplate.update(query,id);
        return  r;
    }
}

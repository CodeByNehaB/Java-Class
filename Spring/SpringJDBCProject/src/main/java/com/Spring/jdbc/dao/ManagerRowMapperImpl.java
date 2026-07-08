package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Manager;
import org.springframework.jdbc.core.RowMapper;

import javax.print.attribute.standard.MediaName;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ManagerRowMapperImpl implements RowMapper<Manager> {


    @Override
    public Manager mapRow(ResultSet rs, int rowNum) throws SQLException {
        Manager manager = new Manager();
        manager.setId(rs.getInt(1));
        manager.setName(rs.getString(2));
        manager.setSalary(rs.getDouble(3));

        return  manager;
    }
}

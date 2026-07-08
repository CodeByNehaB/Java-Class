package com.Spring.jdbc.dao;

import com.Spring.jdbc.entities.Manager;

public interface ManagerDao {

    public int insert(Manager manager);

    public int update(Manager manager);

    public int delete(int id);

}

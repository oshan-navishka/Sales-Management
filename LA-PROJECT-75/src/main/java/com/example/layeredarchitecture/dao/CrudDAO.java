package com.example.layeredarchitecture.dao;

import com.example.layeredarchitecture.dao.custom.QueryDAO;
import com.example.layeredarchitecture.model.CustomerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CrudDAO <T> extends SuperDAO {
    public ArrayList<T> getAll() throws SQLException, ClassNotFoundException;

    public boolean save(T customerDTO) throws SQLException, ClassNotFoundException;

    public boolean update(T customerDTO) throws SQLException, ClassNotFoundException;

    public boolean delete(T customerDTO) throws SQLException, ClassNotFoundException;

    public String generateNewID() throws SQLException, ClassNotFoundException;

    public boolean exists(T customerDTO) throws SQLException, ClassNotFoundException;

    public T find(T customerDTO) throws SQLException, ClassNotFoundException;
}

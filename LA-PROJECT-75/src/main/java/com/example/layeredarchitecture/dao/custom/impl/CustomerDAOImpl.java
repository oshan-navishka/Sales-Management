package com.example.layeredarchitecture.dao.custom.impl;


import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.custom.CustomerDAO;
import com.example.layeredarchitecture.model.CustomerDTO;

import java.sql.*;
import java.util.ArrayList;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public ArrayList<CustomerDTO> getAll() throws SQLException, ClassNotFoundException {
       /* Connection connection = DBConnection.getDbConnection().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery("SELECT * FROM Customer");*/

        ResultSet rst = CRUDUtil.execute("SELECT * FROM Customer");

        ArrayList<CustomerDTO> customers=new ArrayList<CustomerDTO>();
        while (rst.next()) {
            String id=rst.getString("id");
            String name=rst.getString("name");
            String address=rst.getString("address");
            CustomerDTO customerDTO=new CustomerDTO(id,name,address);
            customers.add(customerDTO);
        }
        return customers;
    }

    @Override
    public boolean save(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = connection.prepareStatement("INSERT INTO Customer (id,name, address) VALUES (?,?,?)");
        pstm.setString(1, id);
        pstm.setString(2, name);
        pstm.setString(3, address);*/

        return CRUDUtil.execute("INSERT INTO Customer (id,name, address) VALUES (?,?,?)",customerDTO.getId(),customerDTO.getName(),customerDTO.getAddress());



        /*pstm.executeUpdate();*/
    }

    @Override
    public boolean update(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = connection.prepareStatement("UPDATE Customer SET name=?, address=? WHERE id=?");
        pstm.setString(1, name);
        pstm.setString(2, address);
        pstm.setString(3, id);*/

        return CRUDUtil.execute("UPDATE Customer SET name=?, address=? WHERE id=?",customerDTO.getName(),customerDTO.getAddress(),customerDTO.getId());

    }

    @Override
    public boolean delete(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = connection.prepareStatement("DELETE FROM Customer WHERE id=?");
        pstm.setString(1, id);*/

        return CRUDUtil.execute("DELETE FROM Customer WHERE id=?",customerDTO.getId());

    }

    @Override
    public String generateNewID() throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        ResultSet rst = connection.createStatement().executeQuery("SELECT id FROM Customer ORDER BY id DESC LIMIT 1;");*/

        ResultSet rst = CRUDUtil.execute("SELECT id FROM Customer ORDER BY id DESC LIMIT 1;");

        if (rst.next()) {
            String id = rst.getString("id");
            int newCustomerId = Integer.parseInt(id.replace("C00-", "")) + 1;
            return String.format("C00-%03d", newCustomerId);
        } else {
            return "C00-001";
        }
    }

    @Override
    public boolean exists(CustomerDTO id) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = connection.prepareStatement("SELECT id FROM Customer WHERE id=?");*/
        ResultSet rst = CRUDUtil.execute("SELECT * FROM Customer WHERE id=?",id.getId());
        return rst.next();

        /*pstm.setString(1, id);*/
       /* return pstm.executeQuery().next();*/
    }

    @Override
    public CustomerDTO find(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {

       /* Connection connection = DBConnection.getDbConnection().getConnection();

        String query = "SELECT * FROM Customer WHERE id=?";
        PreparedStatement pstm = connection.prepareStatement(query);*/

        ResultSet rst = CRUDUtil.execute("SELECT * FROM Customer WHERE id=?", customerDTO.getId());
       /* pstm.setString(1, id);*/
        /*ResultSet rst = pstm.executeQuery();*/
        if (rst.next()) {
            return new CustomerDTO(
                    rst.getString("id"),
                    rst.getString("name"),
                    rst.getString("address")
            );
        }
        return null;
    }

}
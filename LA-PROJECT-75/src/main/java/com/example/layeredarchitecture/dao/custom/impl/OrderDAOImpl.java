package com.example.layeredarchitecture.dao.custom.impl;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.CrudDAO;
import com.example.layeredarchitecture.dao.custom.OrderDAO;
import com.example.layeredarchitecture.model.OrderDTO;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class OrderDAOImpl implements OrderDAO{

    @Override
    public String generateNewID() throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        Statement stm = connection.createStatement();
        ResultSet rst = stm.executeQuery("SELECT oid FROM `Orders` ORDER BY oid DESC LIMIT 1;");*/

        ResultSet rst = CRUDUtil.execute("SELECT oid FROM `Orders` ORDER BY oid DESC LIMIT 1;");

        return rst.next() ? String.format("OID-%03d",
                (Integer.parseInt(rst.getString("oid")
                        .replace("OID-", "")) + 1)) : "OID-001";
    }

    @Override
    public boolean exists(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement stm = connection.prepareStatement("SELECT oid FROM `Orders` WHERE oid=?");
        stm.setString(1, orderId);
        return stm.executeQuery().next();*/
        ResultSet rst = CRUDUtil.execute("SELECT oid FROM `Orders` WHERE oid=?", orderDTO.getOrderId());
        return rst.next();
    }

    @Override
    public ArrayList<OrderDTO> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean save(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
       /* Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement stm = connection.prepareStatement("INSERT INTO `Orders` (oid, date, customerID) VALUES (?,?,?)");
        stm.setString(1, orderId);
        stm.setDate(2, Date.valueOf(localDate));
        stm.setString(3, customerId);
        return stm.executeUpdate() > 0;*/

        return CRUDUtil.execute("INSERT INTO `Orders` (oid, date, customerID) VALUES (?,?,?)",orderDTO.getOrderId(),orderDTO.getOrderDate(),orderDTO.getCustomerId());
    }

    @Override
    public boolean update(OrderDTO customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public OrderDTO find(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        ResultSet rst = CRUDUtil.execute("SELECT * FROM `Orders` WHERE oid=?", orderDTO.getOrderId());
        if (rst.next()) {
            return new OrderDTO(
                    rst.getString("oid"),
                    rst.getString("date"),
                    rst.getString("customerID")
            );
        }
        return null;
    }

    @Override
    public boolean delete(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM `Orders` WHERE oid=?",orderDTO.getOrderId());
    }

}
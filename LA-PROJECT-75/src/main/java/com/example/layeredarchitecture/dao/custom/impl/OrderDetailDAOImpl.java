package com.example.layeredarchitecture.dao.custom.impl;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.custom.OrderDetaiDAO;
import com.example.layeredarchitecture.model.OrderDetailDTO;
import com.example.layeredarchitecture.view.tdm.OrderDetailTM;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;

public class OrderDetailDAOImpl implements OrderDetaiDAO {

    @Override
    public ArrayList<OrderDetailDTO> searchOrderId(String orderId) throws SQLException, ClassNotFoundException {
        ResultSet rst = CRUDUtil.execute("SELECT * FROM OrderDetails WHERE oid=?", orderId);
        ArrayList<OrderDetailDTO> orderDetails = new ArrayList<>();
        while (rst.next()) {
            OrderDetailDTO detail = new OrderDetailDTO(
                    rst.getString("oid"),
                    rst.getString("itemCode"),
                    rst.getInt("qty"),
                    rst.getBigDecimal("unitPrice")
            );
            orderDetails.add(detail);
        }
        return orderDetails;
    }

    @Override
    public ArrayList<OrderDetailDTO> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean save(OrderDetailDTO orderDetailDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement stm = connection.prepareStatement("INSERT INTO OrderDetails (oid, itemCode, unitPrice, qty) VALUES (?,?,?,?)");

        stm.setString(1, orderDetailDTO.getOrderId());
        stm.setString(2, orderDetailDTO.getItemCode());
        stm.setBigDecimal(3, orderDetailDTO.getUnitPrice());
        stm.setInt(4, orderDetailDTO.getQty());
        return stm.executeUpdate()>0;*/

        return CRUDUtil.execute("INSERT INTO OrderDetails (oid, itemCode, unitPrice, qty) VALUES (?,?,?,?)",orderDetailDTO.getOrderId(),orderDetailDTO.getItemCode(),orderDetailDTO.getUnitPrice(),orderDetailDTO.getQty());
    }

    @Override
    public boolean update(OrderDetailDTO customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }


    @Override
    public boolean delete(OrderDetailDTO orderDetailDTO) throws SQLException, ClassNotFoundException {
        return CRUDUtil.execute("DELETE FROM OrderDetails WHERE oid=?", orderDetailDTO.getOrderId());
    }

    @Override
    public String generateNewID() throws SQLException, ClassNotFoundException {
        return "";
    }

    @Override
    public boolean exists(OrderDetailDTO customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public OrderDetailDTO find(OrderDetailDTO customerDTO) throws SQLException, ClassNotFoundException {
        return null;
    }

    public ArrayList<OrderDetailDTO> getAllOrders() throws SQLException, ClassNotFoundException {

        ResultSet rst = CRUDUtil.execute(
                "SELECT item.code, item.description, orderdetails.qty, orderdetails.unitPrice " +
                        "FROM item JOIN orderdetails ON item.code = orderdetails.itemCode"
        );

        ArrayList<OrderDetailDTO> list = new ArrayList<>();

        while (rst.next()) {
            list.add(new OrderDetailDTO(
                    rst.getString("code"),
                    rst.getString("description"),
                    rst.getInt("qty"),
                    rst.getBigDecimal("unitPrice")
            ));
        }
        return list;
    }

}

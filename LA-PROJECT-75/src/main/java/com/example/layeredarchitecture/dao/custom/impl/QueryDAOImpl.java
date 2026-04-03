package com.example.layeredarchitecture.dao.custom.impl;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.custom.QueryDAO;
import com.example.layeredarchitecture.model.OrderDetailDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class QueryDAOImpl implements QueryDAO {

    public ArrayList<OrderDetailDTO>getAllOrderDetails() throws SQLException, ClassNotFoundException {
        ArrayList<OrderDetailDTO> orderDetailTMArrayList = new ArrayList<>();

        ResultSet rst = CRUDUtil.execute("SELECT item.code, item.description, orderdetails.qty , orderdetails.unitPrice\n" +
                "FROM item\n" +
                "JOIN orderdetails\n" +
                "ON item.code = orderdetails.itemCode;");

        ArrayList<OrderDetailDTO> orderDetailTMArrayList1 = new ArrayList<>();
        while (rst.next()) {
            String itemCode = rst.getString("code");
            String itemDescription = rst.getString("description");
            int orderdetailsQty = rst.getInt("qty");
            double unitPrice = rst.getDouble("unitPrice");
            OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
            orderDetailTMArrayList1.add(orderDetailDTO);
        }
        return orderDetailTMArrayList;
    }

}

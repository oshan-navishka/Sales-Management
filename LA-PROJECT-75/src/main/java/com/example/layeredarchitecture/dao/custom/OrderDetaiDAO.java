package com.example.layeredarchitecture.dao.custom;

import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.CrudDAO;
import com.example.layeredarchitecture.model.OrderDetailDTO;
import com.example.layeredarchitecture.view.tdm.OrderDetailTM;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public interface OrderDetaiDAO extends CrudDAO <OrderDetailDTO> {
    public ArrayList<OrderDetailDTO> searchOrderId(String orderId) throws SQLException, ClassNotFoundException;

    public ArrayList<OrderDetailDTO> getAllOrders() throws SQLException, ClassNotFoundException;
}

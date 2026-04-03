package com.example.layeredarchitecture.bo.custom;

import com.example.layeredarchitecture.bo.SuperBo;
import com.example.layeredarchitecture.model.CustomerDTO;
import com.example.layeredarchitecture.model.ItemDTO;
import com.example.layeredarchitecture.model.OrderDTO;
import com.example.layeredarchitecture.model.OrderDetailDTO;
import com.example.layeredarchitecture.view.tdm.OrderDetailTM;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public interface PlaceOrderBO extends SuperBo {

    public boolean existsCustomer(CustomerDTO id) throws SQLException, ClassNotFoundException;

    public String generateNewID() throws SQLException, ClassNotFoundException;

    public ArrayList<OrderDTO> getAll() throws SQLException, ClassNotFoundException;

    public boolean saveOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException;

    public boolean updateOrders(OrderDTO customerDTO) throws SQLException, ClassNotFoundException;

    public OrderDTO findOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException;

    public boolean deleteOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException;

    public ArrayList<ItemDTO> getAllItem() throws SQLException, ClassNotFoundException;

    public ItemDTO findItem(ItemDTO itemDTO) throws SQLException, ClassNotFoundException;

    public boolean existsItem(ItemDTO id) throws SQLException, ClassNotFoundException;

    public boolean existsOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException;

    public boolean updateItem(ItemDTO itemDTO) throws SQLException, ClassNotFoundException;

    public boolean saveOrderDetails(OrderDetailDTO orderDetailDTO) throws SQLException, ClassNotFoundException;

    public CustomerDTO findCustomer(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException;

    public ArrayList<CustomerDTO> getAllCustomers() throws SQLException, ClassNotFoundException;

    public ArrayList<OrderDetailDTO> searchOrderId(String orderId) throws SQLException, ClassNotFoundException;

    public boolean trncaction(String orderId, LocalDate orderDate, String customerId, List<OrderDetailDTO> orderDetails);

    public ArrayList<OrderDetailTM> getAllOrders() throws SQLException, ClassNotFoundException;
}

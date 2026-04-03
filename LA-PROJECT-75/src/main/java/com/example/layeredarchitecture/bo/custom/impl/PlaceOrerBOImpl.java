package com.example.layeredarchitecture.bo.custom.impl;

import com.example.layeredarchitecture.bo.custom.PlaceOrderBO;
import com.example.layeredarchitecture.dao.CRUDUtil;
import com.example.layeredarchitecture.dao.DaoFactory;
import com.example.layeredarchitecture.dao.custom.CustomerDAO;
import com.example.layeredarchitecture.dao.custom.ItemDAO;
import com.example.layeredarchitecture.dao.custom.OrderDAO;
import com.example.layeredarchitecture.dao.custom.OrderDetaiDAO;
import com.example.layeredarchitecture.db.DBConnection;
import com.example.layeredarchitecture.model.CustomerDTO;
import com.example.layeredarchitecture.model.ItemDTO;
import com.example.layeredarchitecture.model.OrderDTO;
import com.example.layeredarchitecture.model.OrderDetailDTO;
import com.example.layeredarchitecture.view.tdm.OrderDetailTM;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PlaceOrerBOImpl implements PlaceOrderBO {

    CustomerDAO customerDAO = (CustomerDAO) DaoFactory.getInstance().getDAO(DaoFactory.DAOType.CUSTOMER);
    OrderDAO orderDAO =  (OrderDAO) DaoFactory.getInstance().getDAO(DaoFactory.DAOType.ORDER);
    ItemDAO itemDAO =  (ItemDAO) DaoFactory.getInstance().getDAO(DaoFactory.DAOType.ITEM);
    OrderDetaiDAO orderDetaiDAO = (OrderDetaiDAO) DaoFactory.getInstance().getDAO(DaoFactory.DAOType.ORDER_DETAIL);

    @Override
    public boolean existsCustomer(CustomerDTO id) throws SQLException, ClassNotFoundException {
        return customerDAO.exists(id);
    }

    @Override
    public String generateNewID() throws SQLException, ClassNotFoundException {
        return orderDAO.generateNewID();
    }

    @Override
    public ArrayList<OrderDTO> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean saveOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
       return orderDAO.save(orderDTO);
    }

    @Override
    public boolean updateOrders(OrderDTO customerDTO) throws SQLException, ClassNotFoundException {
        return orderDAO.update(customerDTO);
    }

    @Override
    public OrderDTO findOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        return orderDAO.find(orderDTO);
    }

    @Override
    public boolean deleteOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        return orderDAO.delete(orderDTO);
    }

    @Override
    public ArrayList<ItemDTO> getAllItem() throws SQLException, ClassNotFoundException {
        return itemDAO.getAll();
    }

    @Override
    public ItemDTO findItem(ItemDTO itemDTO) throws SQLException, ClassNotFoundException {

        return itemDAO.find(itemDTO);
    }

    @Override
    public boolean existsItem(ItemDTO id) throws SQLException, ClassNotFoundException {
        return itemDAO.exists(id);
    }

    @Override
    public boolean existsOrders(OrderDTO orderDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement stm = connection.prepareStatement("SELECT oid FROM `Orders` WHERE oid=?");
        stm.setString(1, orderId);
        return stm.executeQuery().next();*/
        ResultSet rst = CRUDUtil.execute("SELECT oid FROM `Orders` WHERE oid=?", orderDTO.getOrderId());
        return rst.next();
    }

    @Override
    public boolean updateItem(ItemDTO itemDTO) throws SQLException, ClassNotFoundException {
        /*Connection connection = DBConnection.getDbConnection().getConnection();
        PreparedStatement pstm = connection.prepareStatement("UPDATE Item SET description=?, unitPrice=?, qtyOnHand=? WHERE code=?");*/

        return CRUDUtil.execute("UPDATE Item SET description=?, unitPrice=?, qtyOnHand=? WHERE code=?",itemDTO.getDescription(), itemDTO.getUnitPrice(), itemDTO.getQtyOnHand(), itemDTO.getCode());

        /*pstm.setString(1, itemDTO.getDescription());
        pstm.setBigDecimal(2, itemDTO.getUnitPrice());
        pstm.setInt(3, itemDTO.getQtyOnHand());
        pstm.setString(4, itemDTO.getCode());*/

        /* return pstm.executeUpdate() > 0;*/
    }

    @Override
    public boolean saveOrderDetails(OrderDetailDTO orderDetailDTO) throws SQLException, ClassNotFoundException {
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
    public CustomerDTO findCustomer(CustomerDTO customerDTO) throws SQLException, ClassNotFoundException {

        return customerDAO.find(customerDTO);
    }

    @Override
    public ArrayList<CustomerDTO> getAllCustomers() throws SQLException, ClassNotFoundException {
        return customerDAO.getAll();
    }

    public ArrayList<OrderDetailDTO> searchOrderId(String orderId) throws SQLException, ClassNotFoundException {
        return orderDetaiDAO.searchOrderId(orderId);
    }

    public boolean trncaction(String orderId, LocalDate orderDate, String customerId, List<OrderDetailDTO> orderDetails) {
        /*Transaction*/
        Connection connection = null;
        try {
            connection = DBConnection.getDbConnection().getConnection();

            /*connection = DBConnection.getDbConnection().getConnection();
            PreparedStatement stm = connection.prepareStatement("SELECT oid FROM `Orders` WHERE oid=?");
            stm.setString(1, orderId);*/
            /*if order id already exist*/

            boolean b1 = existsOrders(new OrderDTO(orderId));
            if (b1){
                System.out.println("yah!");
            }

            connection.setAutoCommit(false);

            /*stm = connection.prepareStatement("INSERT INTO `Orders` (oid, date, customerID) VALUES (?,?,?)");
            stm.setString(1, orderId);
            stm.setDate(2, Date.valueOf(orderDate));
            stm.setString(3, customerId);*/

            boolean b2 = saveOrders(new OrderDTO(orderId,orderDate,customerId));

            if (!b2) {
                connection.rollback();
                connection.setAutoCommit(true);
                return false;
            }

            /*stm = connection.prepareStatement("INSERT INTO OrderDetails (oid, itemCode, unitPrice, qty) VALUES (?,?,?,?)");*/

            for (OrderDetailDTO detail : orderDetails) {
                boolean b3 = saveOrderDetails(detail);

                if (!b3) {
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return false;
                }

//                //Search & Update Item
                ItemDTO item = findItem(new ItemDTO(detail.getItemCode()));
                item.setQtyOnHand(item.getQtyOnHand() - detail.getQty());

                /*PreparedStatement pstm = connection.prepareStatement("UPDATE Item SET description=?, unitPrice=?, qtyOnHand=? WHERE code=?");
                pstm.setString(1, item.getDescription());
                pstm.setBigDecimal(2, item.getUnitPrice());
                pstm.setInt(3, item.getQtyOnHand());
                pstm.setString(4, item.getCode());*/

                boolean b4 = updateItem(item);

                if (!b4) {
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return false;
                }
            }

            connection.commit();
            connection.setAutoCommit(true);
            return true;

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
    }
    public ArrayList<OrderDetailTM> getAllOrders() throws SQLException, ClassNotFoundException {

        ArrayList<OrderDetailDTO> dtoList = orderDetaiDAO.getAllOrders();
        ArrayList<OrderDetailTM> tmList = new ArrayList<>();

        for (OrderDetailDTO dto : dtoList) {

            BigDecimal total = dto.getUnitPrice()
                    .multiply(BigDecimal.valueOf(dto.getQty()));

            tmList.add(new OrderDetailTM(
                    dto.getItemCode(),
                    dto.getDescription(),
                    dto.getQty(),
                    dto.getUnitPrice(),
                    total
            ));
        }
        return tmList;
    }

}

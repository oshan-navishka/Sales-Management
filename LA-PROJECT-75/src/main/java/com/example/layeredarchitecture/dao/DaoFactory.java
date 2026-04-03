package com.example.layeredarchitecture.dao;

import com.example.layeredarchitecture.dao.custom.CustomerDAO;
import com.example.layeredarchitecture.dao.custom.impl.*;

import java.sql.SQLException;

public class DaoFactory {
    private static DaoFactory instance;
    private DaoFactory() {}
    public static DaoFactory getInstance() {
        return instance == null ? instance = new DaoFactory() : instance;
    }

    public enum DAOType{
       CUSTOMER,
        ITEM,
        ORDER,
        ORDER_DETAIL,
        QUERY,

    }

    public SuperDAO getDAO(DAOType daoType) {
        switch (daoType) {
            case CUSTOMER:
                return new CustomerDAOImpl();
            case ITEM:
                return new ItemDAOImpl();
            case ORDER:
                return new OrderDAOImpl();
            case ORDER_DETAIL:
                return new OrderDetailDAOImpl();
            case QUERY:
                return new QueryDAOImpl();
            default:
                return null;
        }
    }

}

package com.example.layeredarchitecture.bo;

import com.example.layeredarchitecture.bo.custom.impl.CustomerBOImpl;
import com.example.layeredarchitecture.bo.custom.impl.ItemBOImpl;
import com.example.layeredarchitecture.bo.custom.impl.PlaceOrerBOImpl;

public class BoFactory {
    private static BoFactory instance;
    private BoFactory(){}
    public static BoFactory getInstance() {
        return instance == null ? instance = new BoFactory() : instance;
    }

    public enum BO_TYPE{
        Customer,
        Item,
        PlaceOrder
    }

    public SuperBo getBO(BO_TYPE bo_type){
        switch(bo_type){
            case Customer:
                return new CustomerBOImpl();
            case  Item:
                return new ItemBOImpl();
            case  PlaceOrder:
                return new PlaceOrerBOImpl();
            default:
                return null;
        }
    }
}

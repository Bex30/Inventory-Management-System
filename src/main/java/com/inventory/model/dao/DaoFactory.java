package com.inventory.model.dao;

import com.inventory.model.dao.impl.ProductDAOImpl;

public class DaoFactory {
    public DaoFactory(){

    }

    public static ProductDAO createProductDao(){
        return new ProductDAOImpl();
    }
}

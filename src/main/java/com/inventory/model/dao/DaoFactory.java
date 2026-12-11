package com.inventory.model.dao;

import com.inventory.db.DB;
import com.inventory.model.dao.impl.ProductDAOimpl;

public class DaoFactory {
    public DaoFactory(){

    }

    public static ProductDAO createProductDao(){
        return new ProductDAOimpl(DB.getConnection());
    }
}

package com.inventory.dao;

import com.inventory.entities.Product;

import java.util.List;

public interface ProductDAO {

    void insert();
    void update (Product obj);
    void deleteById(Integer id);
    Product findById(Integer id);
    List<Product> findAll();
}

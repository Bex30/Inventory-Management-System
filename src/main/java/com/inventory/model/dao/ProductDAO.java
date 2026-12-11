package com.inventory.model.dao;

import com.inventory.model.entities.Product;

import java.util.List;

public interface ProductDAO {

    void insert(Product obj);
    void update (Product obj);
    void deleteById(Integer id);
    Product findById(Integer id);
    List<Product> findAll();
}

package com.inventory.application;

import com.inventory.db.DB;
import com.inventory.model.dao.DaoFactory;
import com.inventory.model.dao.ProductDAO;
import com.inventory.model.entities.Product;

import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Teste!!!!!!!!!!!!!!!!!");

        System.out.println("=== findAll =====");
        ProductDAO product = DaoFactory.createProductDao();
        List<Product> list = new ArrayList<>();
        list = product.findAll();
        for (Product p : list) {
            System.out.println(p);
        }

        /*System.out.println("=== Insert =====");
        Product newProduct = new Product(null, "Headset", new BigDecimal(140), 10);
        product.insert(newProduct);
        System.out.println("Done!");
*/

        System.out.println("\n=== findbyId =====");
        Product p = product.findById(3);
        System.out.println(p);


        System.out.println("\n=== update =====");
        p = product.findById(1);
        p.setName("Teclado");
        product.update(p);
        System.out.println("Updated!--");

        System.out.println("\n=== delete =====");
        System.out.println("Enter id for delete test: ");
        int id = sc.nextInt();
        product.deleteById(id);
        System.out.println("Delete completed!");

        DB.getConnection();
    }
}


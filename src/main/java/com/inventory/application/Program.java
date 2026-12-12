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


        System.out.println("=== findAll =====");
        ProductDAO product = DaoFactory.createProductDao();
        List<Product> list = product.findAll();;
        for (Product p : list) {
            System.out.println(p);
        }

        System.out.println("=== Insert =====");
        Product newProduct = new Product(null, "Teste",
                new BigDecimal(140), 1);
        product.insert(newProduct);
        System.out.println("Done!");


        System.out.println("\n=== findbyId =====");
        Product p = product.findById(3);
        System.out.println(p);


        System.out.println("\n=== update =====");
        p = product.findById(1);
        p.setName("Teclado");
        product.update(p);
        System.out.println("Updated!--");

        /*
        System.out.println("\n=== delete =====");
        System.out.println("Enter id for delete: ");
        int id = sc.nextInt();
        product.deleteById(id);
        System.out.println("Delete completed!");

        System.out.println("\n=== AddStock =====");
        System.out.println("Enter id for add stock: ");
           int id = sc.nextInt();
        System.out.println("How much in " + product.findById(id).getName());
            int quantity = sc.nextInt();
            product.addStock(id, quantity);
*/
        System.out.println("\n=== RemoveStock =====");
        System.out.print("Enter id for remove stock: ");
        int id = sc.nextInt();
        System.out.println("How much in " + product.findById(id).getName() + ": ");
        int quantity = sc.nextInt();
        product.removeStock(id, quantity);

    }
}


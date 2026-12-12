package com.inventory.application;

import com.inventory.db.DbException;
import com.inventory.model.dao.DaoFactory;
import com.inventory.model.dao.ProductDAO;
import com.inventory.model.entities.Product;

import java.util.concurrent.CountDownLatch;

public class ConcurrencyTest {
    public static void main(String[] args) {



        CountDownLatch latch = new CountDownLatch(2);
        ProductDAO Product = DaoFactory.createProductDao();
        Product p = Product.findById(6);
        p.setQuantity(1);
        Product.update(p);
        System.out.println(p);


        Thread t1 = new Thread(() -> {
            System.out.println("Teste1");
            try {
                latch.countDown();
                latch.await();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            try {
                Product.removeStock(6, 1);

                System.out.println("Sucesso!");
            }
            catch (DbException e){
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {
            System.out.println("Teste2");
            try {
                latch.countDown();
                latch.await();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            try {
                Product.removeStock(6, 1);

                System.out.println("Sucesso!");
            }
            catch (DbException e){
                e.printStackTrace();
            }

        });

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }

        p = Product.findById(p.getId());
        System.out.println(p);


    }
}

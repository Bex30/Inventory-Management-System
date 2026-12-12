package com.inventory.application;

import com.inventory.db.DbException;
import com.inventory.model.dao.DaoFactory;
import com.inventory.model.dao.ProductDAO;
import com.inventory.model.entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

public class ConcurrencyTest {
    public static void main(String[] args) {


        int totalThreads = 10;
        CountDownLatch latch = new CountDownLatch(totalThreads);
        ProductDAO productDao = DaoFactory.createProductDao();

        Product p = productDao.findById(6);
        int id = p.getId();
        p.setQuantity(5);
        productDao.update(p);
        System.out.println(p);

        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < totalThreads; i++) {
            Thread t = new Thread(() -> thread(latch, productDao, id));
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        p = productDao.findById(p.getId());
        System.out.println(p);

    }

    private static void thread(CountDownLatch latch, ProductDAO Product, Integer id){
        System.out.println("Teste");
        try {
            latch.countDown();
            latch.await();
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        try {
            Product.removeStock(id, 1);

            System.out.println("Sucesso!");
        }
        catch (DbException e){
            e.printStackTrace();
        }
    }
}

package com.inventory.application;

import com.inventory.db.DB;

import java.sql.Connection;

public class Program {
    static void main(String[] args) {
        Connection conn = null;
        conn = DB.getConnection();
        DB.closeConnection();

        System.out.println("Conexão estabelecida!");

    }
}

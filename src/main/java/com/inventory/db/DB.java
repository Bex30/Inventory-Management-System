package com.inventory.db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB  {

    private static Connection conn = null;

    public static Connection getConnection(){
        if(conn == null){
            try {
               conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory_management", "root", "1234567" );

            }
            catch (SQLException e){
                throw new DbException(e.getMessage());
            }

        }
        return conn;
    }

    public static void closeConnection(){
        if (conn != null) {
            try {
                conn.close();
                conn = null;
            } catch (SQLException e) {
                throw new DbException(e.getMessage());
            }
        }
    }





}

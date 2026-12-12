package com.inventory.db;


import java.sql.*;

public class DB  {


    public static Connection getConnection(){

            try {
                return DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory_management", "root", "12345678" );

            }
            catch (SQLException e){
                throw new DbException(e.getMessage());
            }


    }

    public static void closeConnection(Connection conn){
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new DbException(e.getMessage());
            }
        }
    }

    public static void closeStatement(Statement st) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
                throw new DbException(e.getMessage());
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                throw new DbException(e.getMessage());
            }
        }
    }


}

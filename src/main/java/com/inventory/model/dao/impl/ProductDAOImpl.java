package com.inventory.model.dao.impl;

import com.inventory.db.DB;
import com.inventory.db.DbException;
import com.inventory.model.dao.ProductDAO;
import com.inventory.model.entities.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {
    Product product;

    public ProductDAOImpl() {

    }

    @Override
    public void insert(Product obj) {
        obj.validate();
        PreparedStatement st = null;

        try (Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "INSERT INTO product "
                            + "(name, price, quantity) VALUES "
                            + "(?, ?, ?)",
                    PreparedStatement.RETURN_GENERATED_KEYS);

            st.setString(1, obj.getName());
            st.setBigDecimal(2, obj.getPrice());
            st.setInt(3, obj.getQuantity());


            int rowsAffected = st.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet rs = st.getGeneratedKeys();
                if (rs.next()) {
                    int id = rs.getInt(1);
                    obj.setId(id);
                }
                DB.closeResultSet(rs);
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatement(st);

        }
    }

    @Override
    public void update(Product obj) {
        obj.validate();
        PreparedStatement st = null;

        try (Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "UPDATE product " +
                            "SET name = ?, price = ?, quantity = ? " +
                            "WHERE id = ?");

            st.setString(1, obj.getName());
            st.setBigDecimal(2, obj.getPrice());
            st.setInt(3, obj.getQuantity());
            st.setInt(4, obj.getId());

            st.executeUpdate();
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement st = null;

        try (Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "DELETE FROM product " +
                            "WHERE id = ?");

            st.setInt(1, id);
            st.executeUpdate();
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public Product findById(Integer id) {
        PreparedStatement st = null;
        ResultSet rs = null;
        try (Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "SELECT * FROM product WHERE id = ?");

            st.setInt(1, id);
            rs = st.executeQuery();
            if (rs.next()) {
                Product p = instantianteProduct(rs);
                return p;
            }
            return null;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatement(st);
        }
    }

    private Product instantianteProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setPrice(rs.getBigDecimal("price"));
        p.setQuantity(rs.getInt("quantity"));
        return p;
    }

    @Override
    public List<Product> findAll() {
        PreparedStatement st = null;
        ResultSet rs = null;
        List<Product> list = new ArrayList<>();
        try (Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "Select * FROM product ");

            rs = st.executeQuery();
            while (rs.next()) {
                Product p = instantianteProduct(rs);
                list.add(p);
            }
            return list;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatement(st);
        }
    }

    @Override
    public void addStock(Integer id, Integer quantity) {
            if (quantity == null||quantity < 1 || id == null || id < 1) {
                throw new IllegalArgumentException("Quantidade ou Id Inválido");
            }

        PreparedStatement st = null;
        try(Connection conn = DB.getConnection()){
            st = conn.prepareStatement(
                    "UPDATE product "
                    + "SET quantity = quantity + ? "
                    + "WHERE id = ?");
            st.setInt(1, quantity);
            st.setInt(2, id);

            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DbException("Produto Inexistente ou Quantidade Inválida");
            }
        }
        catch (SQLException e){
           throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public void removeStock(Integer id, Integer quantity) {
        if (quantity < 1 || id == null || id < 1){
            throw new IllegalArgumentException("Quantidade ou Id Inválido");
        }
        PreparedStatement st = null;
        try(Connection conn = DB.getConnection()) {
            st = conn.prepareStatement(
                    "UPDATE product "
                            + "SET quantity = quantity - ? "
                            + "WHERE id = ? AND quantity >= ?");
            st.setInt(1, quantity);
            st.setInt(2, id);
            st.setInt(3, quantity);


            int rowsAffected = st.executeUpdate();
            if(rowsAffected == 0){
                throw new DbException("Produto Inexistente ou Quantidade Inválida");
            }
        }
        catch (SQLException e){
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
        }
    }
}

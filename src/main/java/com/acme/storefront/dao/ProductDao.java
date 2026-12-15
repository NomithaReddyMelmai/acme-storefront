package com.acme.storefront.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.acme.storefront.db.Database;
import com.acme.storefront.model.Product;

public class ProductDao {

    public List<Product> findAll() throws SQLException {
        List<Product> products = new ArrayList<>();
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM products ORDER BY id");
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                products.add(toProduct(rows));
            }
        }
        return products;
    }

    /** Returns null when there is no such product. */
    public Product findById(int id) throws SQLException {
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement("SELECT * FROM products WHERE id = ?")) {
            statement.setInt(1, id);
            try (ResultSet rows = statement.executeQuery()) {
                return rows.next() ? toProduct(rows) : null;
            }
        }
    }

    private Product toProduct(ResultSet rows) throws SQLException {
        return new Product(rows.getInt("id"), rows.getString("name"), rows.getString("description"),
                rows.getBigDecimal("price"));
    }
}

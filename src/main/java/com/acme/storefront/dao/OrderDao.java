package com.acme.storefront.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.acme.storefront.db.Database;
import com.acme.storefront.model.Cart;
import com.acme.storefront.model.CartItem;
import com.acme.storefront.model.Order;

public class OrderDao {

    public int insert(Connection connection, String customer, Cart cart) throws SQLException {
        int orderId;
        String orderSql = "INSERT INTO orders (customer, subtotal) VALUES (?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, customer);
            statement.setBigDecimal(2, cart.getSubtotal());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                keys.next();
                orderId = keys.getInt(1);
            }
        }
        String itemSql = "INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(itemSql)) {
            for (CartItem item : cart.getItems()) {
                statement.setInt(1, orderId);
                statement.setInt(2, item.getProduct().getId());
                statement.setInt(3, item.getQuantity());
                statement.setBigDecimal(4, item.getProduct().getPrice());
                statement.addBatch();
            }
            statement.executeBatch();
        }
        return orderId;
    }

    /** Reads the payment status straight from billing's invoices table. */
    public List<Order> findAll() throws SQLException {
        String sql = "SELECT o.id, o.customer, o.subtotal, o.created_at, i.id AS invoice_id, i.status AS invoice_status "
                + "FROM orders o JOIN invoices i ON i.order_id = o.id ORDER BY o.id DESC";
        List<Order> orders = new ArrayList<>();
        try (Connection connection = Database.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                orders.add(new Order(rows.getInt("id"), rows.getString("customer"), rows.getBigDecimal("subtotal"),
                        rows.getTimestamp("created_at"), rows.getInt("invoice_id"), rows.getString("invoice_status")));
            }
        }
        return orders;
    }
}

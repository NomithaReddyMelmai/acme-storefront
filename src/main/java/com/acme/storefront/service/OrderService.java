package com.acme.storefront.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.acme.billing.service.InvoiceService;
import com.acme.storefront.dao.OrderDao;
import com.acme.storefront.db.Database;
import com.acme.storefront.model.Cart;
import com.acme.storefront.model.Order;

public class OrderService {

    private static final int MAX_CUSTOMER_LENGTH = 100;

    private final OrderDao orders = new OrderDao();
    private final InvoiceService invoiceService = new InvoiceService();

    /** Saves the order and asks billing for its invoice, both or neither. */
    public void placeOrder(String customer, Cart cart) throws SQLException {
        String name = customer == null ? "" : customer.trim();
        if (name.isEmpty() || name.length() > MAX_CUSTOMER_LENGTH) {
            throw new IllegalArgumentException("Enter your name (up to 100 characters).");
        }
        if (cart.isEmpty()) {
            throw new IllegalArgumentException("Your cart is empty.");
        }
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            int orderId = orders.insert(connection, name, cart);
            invoiceService.createInvoice(connection, orderId, name, cart.getSubtotal());
            connection.commit();
        }
        cart.clear();
    }

    public List<Order> listOrders() throws SQLException {
        return orders.findAll();
    }
}

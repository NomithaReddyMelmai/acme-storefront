package com.acme.storefront.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final String customer;
    private final BigDecimal subtotal;
    private final Timestamp createdAt;
    private final int invoiceId;
    private final String invoiceStatus;

    public Order(int id, String customer, BigDecimal subtotal, Timestamp createdAt, int invoiceId, String invoiceStatus) {
        this.id = id;
        this.customer = customer;
        this.subtotal = subtotal;
        this.createdAt = createdAt;
        this.invoiceId = invoiceId;
        this.invoiceStatus = invoiceStatus;
    }

    public int getId() { return id; }

    public String getCustomer() { return customer; }

    public BigDecimal getSubtotal() { return subtotal; }

    public Timestamp getCreatedAt() { return createdAt; }

    public int getInvoiceId() { return invoiceId; }

    public String getInvoiceStatus() { return invoiceStatus; }
}

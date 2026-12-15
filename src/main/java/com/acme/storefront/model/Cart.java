package com.acme.storefront.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The shopping cart, kept in the visitor's session. */
public class Cart implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final int MAX_QUANTITY = 99;

    private final Map<Integer, CartItem> items = new LinkedHashMap<>();

    public void add(Product product, int quantity) {
        CartItem current = items.get(product.getId());
        int total = quantity + (current == null ? 0 : current.getQuantity());
        items.put(product.getId(), new CartItem(product, Math.min(total, MAX_QUANTITY)));
    }

    public void remove(int productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public BigDecimal getSubtotal() {
        return items.values().stream().map(CartItem::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}

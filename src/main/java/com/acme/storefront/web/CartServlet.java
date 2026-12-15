package com.acme.storefront.web;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.acme.billing.service.TaxCalculator;
import com.acme.storefront.dao.ProductDao;
import com.acme.storefront.model.Cart;
import com.acme.storefront.model.Product;
import com.acme.storefront.service.OrderService;

/** Page 3: the cart and checkout. */
public class CartServlet extends HttpServlet {

    private static final String CART = "cart";

    private final ProductDao products = new ProductDao();
    private final OrderService orderService = new OrderService();
    private final TaxCalculator taxCalculator = new TaxCalculator();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        BigDecimal subtotal = cart(request).getSubtotal();
        BigDecimal tax = taxCalculator.taxFor(subtotal);
        request.setAttribute("tax", tax);
        request.setAttribute("total", subtotal.add(tax));
        request.getRequestDispatcher("/WEB-INF/jsp/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = String.valueOf(request.getParameter("action"));
            switch (action) {
                case "add":
                    add(request);
                    break;
                case "remove":
                    cart(request).remove(Integer.parseInt(request.getParameter("productId")));
                    break;
                case "checkout":
                    orderService.placeOrder(request.getParameter("customer"), cart(request));
                    response.sendRedirect(request.getContextPath() + "/orders");
                    return;
                default:
                    throw new IllegalArgumentException("Unknown action.");
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number");
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void add(HttpServletRequest request) throws SQLException {
        Product product = products.findById(Integer.parseInt(request.getParameter("productId")));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        if (product == null || quantity < 1) {
            throw new IllegalArgumentException("Choose a product and a quantity of at least 1.");
        }
        cart(request).add(product, quantity);
    }

    private Cart cart(HttpServletRequest request) {
        Cart cart = (Cart) request.getSession().getAttribute(CART);
        if (cart == null) {
            cart = new Cart();
            request.getSession().setAttribute(CART, cart);
        }
        return cart;
    }
}

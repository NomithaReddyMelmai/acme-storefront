package com.acme.storefront.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.acme.storefront.dao.ProductDao;
import com.acme.storefront.service.OrderService;

/** Page 1: welcome page. */
public class HomeServlet extends HttpServlet {

    private final ProductDao products = new ProductDao();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("productCount", products.findAll().size());
            request.setAttribute("orderCount", orderService.listOrders().size());
            request.getRequestDispatcher("/WEB-INF/jsp/home.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

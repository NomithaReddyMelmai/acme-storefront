package com.acme.storefront.web;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.acme.storefront.dao.ProductDao;

/** Page 2: the product list. */
public class ProductServlet extends HttpServlet {

    private final ProductDao products = new ProductDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("products", products.findAll());
            request.getRequestDispatcher("/WEB-INF/jsp/products.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

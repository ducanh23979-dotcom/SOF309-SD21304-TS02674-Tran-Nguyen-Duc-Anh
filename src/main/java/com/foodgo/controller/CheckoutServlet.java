package com.foodgo.controller;

import com.foodgo.dao.OrderDAO;
import com.foodgo.model.CartItem;
import com.foodgo.util.CheckoutValidator;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) req.getSession().getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
        }
        req.setAttribute("cart", cart.values());
        req.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(req, resp);
    }

    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name"), phone = req.getParameter("phone"),
                address = req.getParameter("address"), note = req.getParameter("note");
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) req.getSession().getAttribute("cart");
        try {
            CheckoutValidator.validate(
                    name,
                    phone,
                    address,
                    cart == null || cart.isEmpty());
        } catch (IllegalArgumentException e) {
            req.setAttribute("error",
                    "Vui long nhap ten, so dien thoai hop le, dia chi va dam bao gio hang khong trong.");
            doGet(req, resp);
            return;
        }
        try {
            int id = new OrderDAO().create(name.trim(), phone.trim(), address.trim(), note, cart.values());
            cart.clear();
            req.setAttribute("orderId", id);
            req.getRequestDispatcher("/WEB-INF/views/success.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Khong the tao don hang", e);
        }
    }
}


package com.foodgo.controller;

import com.foodgo.dao.ProductDAO;
import com.foodgo.dao.OrderDAO;
import com.foodgo.model.Product;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductDAO dao = new ProductDAO();

            // Xác định tab đang mở
            String status = req.getParameter("status");
            boolean active = !"hidden".equals(status);

            req.setAttribute(
                "status",
                active ? "active" : "hidden"
            );

            // Lấy sản phẩm theo trạng thái
            req.setAttribute(
                "products",
                dao.findAllByStatus(active)
            );

            req.setAttribute("categories", dao.categories());

            req.setAttribute(
                "orders",
                new OrderDAO().allOrders()
            );

            req.getRequestDispatcher(
                "/WEB-INF/views/admin.jsp"
            ).forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductDAO dao = new ProductDAO();

            String action = req.getParameter("action");

            if ("delete".equals(action)) {

                int id = getRequiredId(req);
                dao.delete(id);

            } else if ("restore".equals(action)) {

                int id = getRequiredId(req);
                dao.restore(id);

            } else if ("save".equals(action)) {

                Product p = new Product();

                p.setId(getRequiredId(req));

                p.setCategoryId(
                    Integer.parseInt(req.getParameter("categoryId"))
                );

                p.setName(req.getParameter("name").trim());
                p.setDescription(req.getParameter("description"));
                p.setPrice(new BigDecimal(req.getParameter("price")));

                p.setStock(
                    Integer.parseInt(req.getParameter("stock"))
                );

                p.setImageUrl(req.getParameter("imageUrl"));
                p.setActive(true);

                if (p.getName().isBlank()
                        || p.getPrice().signum() < 0
                        || p.getStock() < 0) {

                    throw new IllegalArgumentException(
                        "Du lieu khong hop le"
                    );
                }

                dao.save(p);

            } else if ("status".equals(action)) {

                new OrderDAO().updateStatus(
                    getRequiredId(req),
                    req.getParameter("status")
                );
            }

            // Giữ nguyên tab sau khi thao tác
            String tab = req.getParameter("tab");

            resp.sendRedirect(
                req.getContextPath() + "/admin?status=" +
                ("hidden".equals(tab) ? "hidden" : "active")
            );

        } catch (Exception e) {
            throw new ServletException(
                "Khong xu ly duoc thao tac Admin: " + e.getMessage(),
                e
            );
        }
    }

    // Kiểm tra ID trước khi chuyển sang int
    private int getRequiredId(HttpServletRequest req)
            throws ServletException {

        String value = req.getParameter("id");

        if (value == null || value.trim().isEmpty()) {
            throw new ServletException("ID san pham dang bi rong");
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new ServletException("ID khong hop le: " + value, e);
        }
    }
}

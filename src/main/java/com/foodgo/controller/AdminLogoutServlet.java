package com.foodgo.controller;
import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/admin/logout")
public class AdminLogoutServlet extends HttpServlet {protected void doGet(HttpServletRequest q,HttpServletResponse p)throws IOException{q.getSession().invalidate();p.sendRedirect(q.getContextPath()+"/");}}

package com.foodgo.controller;
import com.foodgo.dao.OrderDAO;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet("/orders")
public class OrderHistoryServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  String phone=req.getParameter("phone");try{if(phone!=null&&!phone.isBlank())req.setAttribute("orders",new OrderDAO().findByPhone(phone.trim()));req.setAttribute("phone",phone==null?"":phone);req.getRequestDispatcher("/WEB-INF/views/orders.jsp").forward(req,resp);}
  catch(Exception e){throw new ServletException(e);}
 }
}

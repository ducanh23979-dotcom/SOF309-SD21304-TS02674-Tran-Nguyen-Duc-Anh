package com.foodgo.controller;
import com.foodgo.dao.ProductDAO;import com.foodgo.model.*;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;import java.util.*;
@WebServlet("/cart")
public class CartServlet extends HttpServlet {
 @SuppressWarnings("unchecked") private Map<Integer,CartItem> cart(HttpSession s){Map<Integer,CartItem> c=(Map<Integer,CartItem>)s.getAttribute("cart");if(c==null){c=new LinkedHashMap<>();s.setAttribute("cart",c);}return c;}
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  String action=req.getParameter("action");Map<Integer,CartItem> c=cart(req.getSession());
  try{
   if("add".equals(action)){int id=Integer.parseInt(req.getParameter("id"));Product p=new ProductDAO().findById(id);if(p!=null){CartItem item=c.get(id);if(item==null)c.put(id,new CartItem(p,1));else item.setQuantity(Math.min(99,item.getQuantity()+1));}}
   else if("remove".equals(action)){c.remove(Integer.parseInt(req.getParameter("id")));}
   else if("clear".equals(action)){c.clear();}
   else if("update".equals(action)){for(String key:req.getParameterMap().keySet())if(key.startsWith("qty_")){int id=Integer.parseInt(key.substring(4));int qty=Integer.parseInt(req.getParameter(key));if(qty<=0)c.remove(id);else if(c.containsKey(id))c.get(id).setQuantity(Math.min(qty,99));}}
   req.setAttribute("cart",c.values());req.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(req,resp);
  }catch(Exception e){throw new ServletException(e);}
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{doGet(req,resp);}
}

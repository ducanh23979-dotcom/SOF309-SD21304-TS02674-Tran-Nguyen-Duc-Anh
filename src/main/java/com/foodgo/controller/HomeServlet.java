package com.foodgo.controller;
import com.foodgo.dao.ProductDAO;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet(urlPatterns={"","/home"})
public class HomeServlet extends HttpServlet {
 protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
  try{String q=req.getParameter("q");String cat=req.getParameter("category");Integer category=(cat==null||cat.isBlank())?null:Integer.valueOf(cat);
   ProductDAO dao=new ProductDAO();req.setAttribute("products",dao.findAll(q,category));req.setAttribute("categories",dao.categories());
   req.setAttribute("q",q==null?"":q);req.setAttribute("selectedCategory",category);
   req.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(req,resp);
  }catch(Exception e){throw new ServletException("Khong tai duoc danh sach mon an",e);}
 }
}

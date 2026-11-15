package com.foodgo.controller;
import com.foodgo.util.*;import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;import java.sql.*;
@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
 protected void doGet(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{q.getRequestDispatcher("/WEB-INF/views/admin-login.jsp").forward(q,p);}
 protected void doPost(HttpServletRequest q,HttpServletResponse p)throws ServletException,IOException{
  String user=q.getParameter("username"),pass=q.getParameter("password");
  try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement("SELECT UserID,Username,PasswordHash,Role FROM Users WHERE Username=? AND IsActive=1")){
   ps.setString(1,user);try(ResultSet rs=ps.executeQuery()){if(rs.next()&&"ADMIN".equals(rs.getString("Role"))&&PasswordUtil.verify(pass,rs.getString("PasswordHash"))){
    HttpSession s=q.getSession();s.setAttribute("adminId",rs.getInt("UserID"));s.setAttribute("adminName",rs.getString("Username"));p.sendRedirect(q.getContextPath()+"/admin");return;
   }}
   q.setAttribute("error","Tai khoan hoac mat khau khong dung");doGet(q,p);
  }catch(Exception e){throw new ServletException(e);}
 }
}

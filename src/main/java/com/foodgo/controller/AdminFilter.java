package com.foodgo.controller;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebFilter;import jakarta.servlet.http.*;import java.io.IOException;
@WebFilter("/admin/*")
public class AdminFilter implements Filter {
 public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException{
  HttpServletRequest req=(HttpServletRequest)request;HttpServletResponse resp=(HttpServletResponse)response;
  String path=req.getRequestURI();if(path.endsWith("/admin/login")||path.endsWith("/admin/logout")){chain.doFilter(request,response);return;}
  if(req.getSession().getAttribute("adminId")==null){resp.sendRedirect(req.getContextPath()+"/admin/login");return;}chain.doFilter(request,response);
 }
}

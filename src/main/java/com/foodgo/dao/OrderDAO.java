package com.foodgo.dao;

import com.foodgo.model.CartItem;
import com.foodgo.util.DBConnection;
import java.sql.*;
import java.math.BigDecimal;
import java.util.*;

public class OrderDAO {
    public int create(String customerName,String phone,String address,String note,Collection<CartItem> items) throws Exception {
        String orderSql="INSERT INTO Orders(CustomerName,Phone,DeliveryAddress,Note,TotalAmount,Status,CreatedAt) VALUES(?,?,?,?,?,'PENDING',GETDATE()); SELECT CAST(SCOPE_IDENTITY() AS INT)";
        String detailSql="INSERT INTO OrderDetails(OrderID,ProductID,Quantity,UnitPrice) VALUES(?,?,?,?)";
        try(Connection c=DBConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                BigDecimal total=items.stream().map(CartItem::getLineTotal).reduce(BigDecimal.ZERO,BigDecimal::add);
                int orderId;
                try(PreparedStatement ps=c.prepareStatement(orderSql)){
                    ps.setString(1,customerName);ps.setString(2,phone);ps.setString(3,address);ps.setString(4,note);ps.setBigDecimal(5,total);
                    try(ResultSet rs=ps.executeQuery()){rs.next();orderId=rs.getInt(1);}
                }
                try(PreparedStatement ps=c.prepareStatement(detailSql)){
                    for(CartItem item:items){ps.setInt(1,orderId);ps.setInt(2,item.getProduct().getId());ps.setInt(3,item.getQuantity());ps.setBigDecimal(4,item.getProduct().getPrice());ps.addBatch();}
                    ps.executeBatch();
                }
                c.commit();return orderId;
            } catch(Exception e){c.rollback();throw e;}
            finally{c.setAutoCommit(true);}
        }
    }
    public List<Map<String,Object>> findByPhone(String phone) throws Exception {
        List<Map<String,Object>> list=new ArrayList<>();
        String sql="SELECT OrderID,CustomerName,Phone,DeliveryAddress,TotalAmount,Status,CreatedAt FROM Orders WHERE Phone=? ORDER BY CreatedAt DESC";
        try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,phone);try(ResultSet rs=ps.executeQuery()){while(rs.next()){
                Map<String,Object> m=new HashMap<>();m.put("id",rs.getInt("OrderID"));m.put("name",rs.getString("CustomerName"));
                m.put("phone",rs.getString("Phone"));m.put("address",rs.getString("DeliveryAddress"));m.put("total",rs.getBigDecimal("TotalAmount"));
                m.put("status",rs.getString("Status"));m.put("created",rs.getTimestamp("CreatedAt"));list.add(m);
            }}
        } return list;
    }
    public List<Map<String,Object>> allOrders() throws Exception {
        List<Map<String,Object>> list=new ArrayList<>();
        try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement("SELECT TOP 100 OrderID,CustomerName,Phone,TotalAmount,Status,CreatedAt FROM Orders ORDER BY CreatedAt DESC");ResultSet rs=ps.executeQuery()){
            while(rs.next()){Map<String,Object> m=new HashMap<>();m.put("id",rs.getInt(1));m.put("name",rs.getString(2));m.put("phone",rs.getString(3));m.put("total",rs.getBigDecimal(4));m.put("status",rs.getString(5));m.put("created",rs.getTimestamp(6));list.add(m);}
        } return list;
    }
    public void updateStatus(int id,String status) throws Exception {
        if(!Set.of("PENDING","CONFIRMED","DELIVERING","COMPLETED","CANCELLED").contains(status))throw new IllegalArgumentException("Trang thai khong hop le");
        try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement("UPDATE Orders SET Status=? WHERE OrderID=?")){
            ps.setString(1,status);ps.setInt(2,id);ps.executeUpdate();
        }
    }
}

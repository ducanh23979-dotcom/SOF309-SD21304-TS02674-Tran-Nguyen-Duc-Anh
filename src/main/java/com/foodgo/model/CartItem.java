package com.foodgo.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class CartItem implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Product product;
    private int quantity;
    public CartItem(Product product, int quantity) { this.product=product; this.quantity=quantity; }
    public Product getProduct(){return product;}
    public int getQuantity(){return quantity;}
    public void setQuantity(int quantity){this.quantity=quantity;}
    public BigDecimal getLineTotal(){return product.getPrice().multiply(BigDecimal.valueOf(quantity));}
}

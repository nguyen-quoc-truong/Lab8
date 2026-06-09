package com.example.lab8;

public class CartItem {
    private Product product;
    private int cartQuantity;

    public CartItem(Product product) {
        this.product = product;
        this.cartQuantity = 1;
    }

    public Product getProduct() { return product; }
    public int getCartQuantity() { return cartQuantity; }
    public void setCartQuantity(int qty) { this.cartQuantity = qty; }
    public void increaseQuantity() { cartQuantity++; }
    public double getSubtotal() { return product.getPrice() * cartQuantity; }
}

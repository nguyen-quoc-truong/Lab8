package com.example.lab8;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems = new ArrayList<>();

    private CartManager() {}

    public static CartManager getInstance() {
        if (instance == null) instance = new CartManager();
        return instance;
    }

    public void addToCart(Product product) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getId() != null &&
                    item.getProduct().getId().equals(product.getId())) {
                item.increaseQuantity();
                return;
            }
        }
        cartItems.add(new CartItem(product));
    }

    public List<CartItem> getCartItems() { return cartItems; }

    public double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartItems) total += item.getSubtotal();
        return total;
    }

    public void removeItem(CartItem item) { cartItems.remove(item); }

    public void clearCart() { cartItems.clear(); }

    public int getItemCount() { return cartItems.size(); }
}

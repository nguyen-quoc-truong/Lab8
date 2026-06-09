package com.example.lab8;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Locale;

public class CartActivity extends AppCompatActivity implements CartAdapter.CartUpdateListener {

    private ListView lvCart;
    private TextView tvCartTotal, tvEmptyCart;
    private Button btnClearCart, btnCheckout, btnBack;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Giỏ hàng");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        lvCart = findViewById(R.id.lvCart);
        tvCartTotal = findViewById(R.id.tvCartTotal);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);
        btnClearCart = findViewById(R.id.btnClearCart);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finish());

        cartItems = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter(this, cartItems, this);
        lvCart.setAdapter(cartAdapter);

        updateUI();

        btnClearCart.setOnClickListener(v -> {
            CartManager.getInstance().clearCart();
            cartAdapter.notifyDataSetChanged();
            updateUI();
        });

        btnCheckout.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Giỏ hàng đang trống!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Đặt hàng thành công! Cảm ơn bạn.", Toast.LENGTH_LONG).show();
                CartManager.getInstance().clearCart();
                cartAdapter.notifyDataSetChanged();
                updateUI();
            }
        });
    }

    @Override
    public void onCartChanged() {
        updateUI();
    }

    private void updateUI() {
        double total = CartManager.getInstance().getTotalPrice();
        tvCartTotal.setText(String.format(Locale.getDefault(), "Tổng tiền: %.0f VNĐ", total));

        boolean isEmpty = cartItems.isEmpty();
        tvEmptyCart.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
        lvCart.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        btnClearCart.setEnabled(!isEmpty);
        btnCheckout.setEnabled(!isEmpty);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}

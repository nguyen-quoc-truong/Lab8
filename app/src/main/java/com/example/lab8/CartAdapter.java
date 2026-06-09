package com.example.lab8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;

import java.util.List;
import java.util.Locale;

public class CartAdapter extends ArrayAdapter<CartItem> {

    public interface CartUpdateListener {
        void onCartChanged();
    }

    private final Context context;
    private final List<CartItem> cartItems;
    private final CartUpdateListener listener;

    public CartAdapter(@NonNull Context context, @NonNull List<CartItem> cartItems, CartUpdateListener listener) {
        super(context, R.layout.item_cart, cartItems);
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        }

        CartItem cartItem = cartItems.get(position);
        Product product = cartItem.getProduct();

        ImageView imgProduct = convertView.findViewById(R.id.imgCartProduct);
        TextView tvName = convertView.findViewById(R.id.tvCartName);
        TextView tvPrice = convertView.findViewById(R.id.tvCartPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvCartQuantity);
        TextView tvSubtotal = convertView.findViewById(R.id.tvCartSubtotal);
        Button btnRemove = convertView.findViewById(R.id.btnRemoveFromCart);

        tvName.setText(product.getName());
        tvPrice.setText(String.format(Locale.getDefault(), "Đơn giá: %.0f VNĐ", product.getPrice()));
        tvQuantity.setText("Số lượng: " + cartItem.getCartQuantity());
        tvSubtotal.setText(String.format(Locale.getDefault(), "Thành tiền: %.0f VNĐ", cartItem.getSubtotal()));

        Glide.with(context)
                .load(product.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(imgProduct);

        btnRemove.setOnClickListener(v -> {
            CartManager.getInstance().removeItem(cartItem);
            notifyDataSetChanged();
            if (listener != null) listener.onCartChanged();
        });

        return convertView;
    }
}

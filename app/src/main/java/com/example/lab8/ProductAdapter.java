package com.example.lab8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends ArrayAdapter<Product> {
    private final Context context;
    private final List<Product> products;
    private final Runnable onCartUpdated;

    public ProductAdapter(@NonNull Context context, int resource,
                          @NonNull List<Product> objects, Runnable onCartUpdated) {
        super(context, resource, objects);
        this.context = context;
        this.products = objects;
        this.onCartUpdated = onCartUpdated;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        }

        Product product = products.get(position);

        ImageView imgProduct = convertView.findViewById(R.id.imgProduct);
        TextView tvName = convertView.findViewById(R.id.tvProductName);
        TextView tvDesc = convertView.findViewById(R.id.tvProductDesc);
        TextView tvPrice = convertView.findViewById(R.id.tvProductPrice);
        TextView tvQuantity = convertView.findViewById(R.id.tvProductQuantity);
        Button btnAddToCart = convertView.findViewById(R.id.btnAddToCart);

        tvName.setText(product.getName());
        tvDesc.setText(product.getDescription());
        tvPrice.setText(String.format(Locale.getDefault(), "Giá: %.0f VNĐ", product.getPrice()));
        tvQuantity.setText("Kho: " + product.getQuantity());

        Glide.with(context)
                .load(product.getImageUrl())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(imgProduct);

        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(product);
            Toast.makeText(context,
                    "Đã thêm \"" + product.getName() + "\" vào giỏ hàng",
                    Toast.LENGTH_SHORT).show();
            if (onCartUpdated != null) onCartUpdated.run();
        });

        return convertView;
    }
}

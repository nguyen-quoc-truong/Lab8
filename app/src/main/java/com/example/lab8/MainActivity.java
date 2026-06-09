package com.example.lab8;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Button btnViewCart, btnSeedData;
    private List<Product> productList;
    private ProductAdapter adapter;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView lvProducts = findViewById(R.id.lvProducts);
        btnViewCart = findViewById(R.id.btnViewCart);
        btnSeedData = findViewById(R.id.btnSeedData);

        productList = new ArrayList<>();
        adapter = new ProductAdapter(this, R.layout.item_product, productList, this::updateCartBadge);
        lvProducts.setAdapter(adapter);

        btnViewCart.setOnClickListener(v ->
                startActivity(new Intent(this, CartActivity.class)));

        btnSeedData.setOnClickListener(v -> {
            if (databaseReference != null) {
                DatabaseSeeder.seedProducts(databaseReference);
                Toast.makeText(this, "Đã cập nhật dữ liệu truyện tranh lên Firebase!", Toast.LENGTH_SHORT).show();
            }
        });

        try {
            FirebaseDatabase db = FirebaseDatabase.getInstance(
                    "https://lab8-80241-default-rtdb.firebaseio.com");
            databaseReference = db.getReference("products");
            loadProducts();
        } catch (Exception e) {
            Toast.makeText(this, "Không kết nối được Firebase, dùng dữ liệu mẫu.", Toast.LENGTH_LONG).show();
            loadLocalSampleData();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }

    private void updateCartBadge() {
        int count = CartManager.getInstance().getItemCount();
        btnViewCart.setText(count > 0 ? "Giỏ hàng (" + count + ")" : "Giỏ hàng");
    }

    private void loadProducts() {
        if (databaseReference == null) return;
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                productList.clear();
                if (snapshot.exists()) {
                    for (DataSnapshot data : snapshot.getChildren()) {
                        Product product = data.getValue(Product.class);
                        if (product != null) productList.add(product);
                    }
                    adapter.notifyDataSetChanged();
                } else {
                    loadLocalSampleData();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this,
                        "Lỗi tải dữ liệu: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                loadLocalSampleData();
            }
        });
    }

    private void loadLocalSampleData() {
        productList.clear();
        productList.add(new Product("1", "Doraemon",
                "Chú mèo máy đến từ tương lai cùng bảo bối thần kỳ",
                18000, 50, "https://covers.openlibrary.org/b/id/8433064-L.jpg"));
        productList.add(new Product("2", "Naruto",
                "Hành trình trở thành Hokage của ninja Uzumaki Naruto",
                25000, 40, "https://covers.openlibrary.org/b/id/7335243-L.jpg"));
        productList.add(new Product("3", "One Piece - Đảo Hải Tặc",
                "Luffy và băng Mũ Rơm đi tìm kho báu One Piece",
                25000, 45, "https://covers.openlibrary.org/b/id/1020563-L.jpg"));
        productList.add(new Product("4", "Dragon Ball - 7 Viên Ngọc Rồng",
                "Songoku phiêu lưu tìm 7 viên ngọc rồng huyền thoại",
                22000, 38, "https://covers.openlibrary.org/b/id/5082471-L.jpg"));
        adapter.notifyDataSetChanged();
        btnSeedData.setVisibility(View.VISIBLE);
    }
}

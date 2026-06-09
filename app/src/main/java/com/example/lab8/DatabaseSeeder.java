package com.example.lab8;

import com.google.firebase.database.DatabaseReference;

import java.util.ArrayList;
import java.util.List;

public class DatabaseSeeder {

    public static void seedProducts(DatabaseReference ref) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("1", "Doraemon",
                "Chú mèo máy đến từ tương lai cùng bảo bối thần kỳ",
                18000, 50,
                "https://covers.openlibrary.org/b/id/8433064-L.jpg"));

        products.add(new Product("2", "Naruto",
                "Hành trình trở thành Hokage của ninja Uzumaki Naruto",
                25000, 40,
                "https://covers.openlibrary.org/b/id/7335243-L.jpg"));

        products.add(new Product("3", "One Piece - Đảo Hải Tặc",
                "Luffy và băng Mũ Rơm đi tìm kho báu One Piece",
                25000, 45,
                "https://covers.openlibrary.org/b/id/1020563-L.jpg"));

        products.add(new Product("4", "Dragon Ball - 7 Viên Ngọc Rồng",
                "Songoku phiêu lưu tìm 7 viên ngọc rồng huyền thoại",
                22000, 38,
                "https://covers.openlibrary.org/b/id/5082471-L.jpg"));

        products.add(new Product("5", "Thám Tử Lừng Danh Conan",
                "Conan phá giải những vụ án bí ẩn hóc búa",
                20000, 60,
                "https://covers.openlibrary.org/b/id/1787458-L.jpg"));

        products.add(new Product("6", "Shin - Cậu Bé Bút Chì",
                "Những tình huống hài hước của cậu bé Shin tinh nghịch",
                18000, 35,
                "https://covers.openlibrary.org/b/id/2737920-L.jpg"));

        products.add(new Product("7", "Thanh Gươm Diệt Quỷ",
                "Tanjiro chiến đấu với lũ quỷ để cứu em gái Nezuko",
                30000, 25,
                "https://covers.openlibrary.org/b/id/9364005-L.jpg"));

        products.add(new Product("8", "Đại Chiến Titan",
                "Nhân loại sinh tồn sau những bức tường trước lũ Titan",
                30000, 28,
                "https://covers.openlibrary.org/b/id/7471058-L.jpg"));

        for (Product product : products) {
            ref.child(product.getId()).setValue(product);
        }
    }
}

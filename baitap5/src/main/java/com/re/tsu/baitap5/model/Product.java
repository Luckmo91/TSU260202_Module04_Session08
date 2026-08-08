package com.re.tsu.baitap5.model;

public class Product {
    private String id;
    private String name;
    private Double price;
    private String imageName; // Lưu tên file ảnh sau khi đổi bằng UUID

    // Constructor, Getters và Setters
    public Product(String id, String name, Double price, String imageName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imageName = imageName;
    }
    // ... (generate getters/setters)
}


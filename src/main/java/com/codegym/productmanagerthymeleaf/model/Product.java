package com.codegym.productmanagerthymeleaf.model;

public class Product {
    // 1. Các thuộc tính (Attributes/Fields)
    private int id;
    private String name;
    private double price;
    private int quantity;

    // 2. Constructor không tham số (No-arg Constructor)
    public Product() {
    }

    // 3. Constructor có đầy đủ tham số (All-args Constructor)
    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // 4. Các Getter và Setter để truy cập/ghi dữ liệu an toàn
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // 5. Ghi đè phương thức toString() để dễ dàng in thông tin sản phẩm ra Console
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}

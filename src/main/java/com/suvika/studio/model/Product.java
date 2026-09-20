package com.suvika.studio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter; // You can use Lombok @Getter and @Setter if you prefer

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products")
@Getter // Optional: if using Lombok for getters/setters
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;
    private String name;
    private String color;
    private String material;
    private BigDecimal price;
    private BigDecimal originalPrice; // This field requires a getter

    @ElementCollection
    private List<String> imageUrls; // Renamed from images

    @ElementCollection
    private List<String> videos;

    private String slug;
    private String category;
    private boolean inStock;

    // Default constructor
    public Product() {}

    // All-args constructor
    public Product(Long id, String sku, String name, String color, String material,
                   BigDecimal price, BigDecimal originalPrice, List<String> images,
                   List<String> videos, String slug, String category, boolean inStock) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.color = color;
        this.material = material;
        this.price = price;
        this.originalPrice = originalPrice;
        this.imageUrls = new java.util.ArrayList<>();
        this.videos = videos;
        this.slug = slug;
        this.category = category;
        this.inStock = inStock;
    }

    // --- ADD THIS GETTER (if not using Lombok @Getter) ---
    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    // Add other getters/setters as needed...
}
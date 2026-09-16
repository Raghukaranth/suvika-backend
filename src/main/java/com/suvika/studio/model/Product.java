package com.suvika.studio.model;

import java.math.BigDecimal;
import java.util.List;

public class Product {
    private Long id;
    private String code;
    private String name;
    private String colorway;
    private String fabric;
    private BigDecimal price;
    private BigDecimal compareAtPrice;
    private List<String> imageUrls; // List array structure 1
    private List<String> videoUrls; // List array structure 2
    private String slug;
    private String collection;
    private boolean active;

    // Required constructor for JSON bindings
    public Product() {}

    // Master Constructor matching your exact parameters
    public Product(Long id, String code, String name, String colorway, String fabric,
                   BigDecimal price, BigDecimal compareAtPrice, List<String> imageUrls,
                   List<String> videoUrls, String slug, String collection, boolean active) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.colorway = colorway;
        this.fabric = fabric;
        this.price = price;
        this.compareAtPrice = compareAtPrice;
        this.imageUrls = imageUrls;
        this.videoUrls = videoUrls;
        this.slug = slug;
        this.collection = collection;
        this.active = active;
    }

    // Getters
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getColorway() { return colorway; }
    public String getFabric() { return fabric; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getCompareAtPrice() { return compareAtPrice; }
    public List<String> getImageUrls() { return imageUrls; }
    public List<String> getVideoUrls() { return videoUrls; }
    public String getSlug() { return slug; }
    public String getCollection() { return collection; }
    public boolean isActive() { return active; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setColorway(String colorway) { this.colorway = colorway; }
    public void setFabric(String fabric) { this.fabric = fabric; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public void setCompareAtPrice(BigDecimal compareAtPrice) { this.compareAtPrice = compareAtPrice; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }
    public void setVideoUrls(List<String> videoUrls) { this.videoUrls = videoUrls; }
    public void setSlug(String slug) { this.slug = slug; }
    public void setCollection(String collection) { this.collection = collection; }
    public void setActive(boolean active) { this.active = active; }
}

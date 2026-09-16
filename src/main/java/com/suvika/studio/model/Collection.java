package com.suvika.studio.model;

public class Collection {
    private String slug;
    private String name;
    private String imageUrl;

    public Collection() {}
    public Collection(String slug, String name, String imageUrl) {
        this.slug = slug;
        this.name = name;
        this.imageUrl = imageUrl;
    }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}

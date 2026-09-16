package com.suvika.studio.service;

import com.suvika.studio.model.Collection;
import com.suvika.studio.model.Product;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final AtomicLong idSeq = new AtomicLong(1);
    private final List<Product> products = new ArrayList<>();
    private final List<Collection> collections = new ArrayList<>();

    public ProductService() {
        seedCollections();
        seedProducts();
    }

    private void seedCollections() {
        collections.add(new Collection("festival-sales", "Festival Sales", "/images/collections/festival-sales.jpg"));
        collections.add(new Collection("tusser", "Tusser", "/images/collections/tusser.jpg"));
        collections.add(new Collection("linens", "Linens", "/images/collections/linens.jpg"));
        collections.add(new Collection("tissue", "Tissue", "/images/collections/tissue.jpg"));
        collections.add(new Collection("satin-crepe", "Satin Crepe", "/images/collections/satin-crepe.jpg"));
    }

    private Product p(String code, String name, String colorway, String fabric,
                      double price, Double compareAt, List<String> imageUrls, List<String> videoUrls,
                      String slug, String collection) {
        return new Product(
                idSeq.getAndIncrement(), code, name, colorway, fabric,
                BigDecimal.valueOf(price),
                compareAt == null ? null : BigDecimal.valueOf(compareAt),
                imageUrls, videoUrls, slug, collection, true
        );
    }

    private void seedProducts() {
        // 1. Example using Local Storage Approach (Relative Paths)
        products.add(p("PSJV281", "PURE BANARASI CREPE SAREE", "BLACK", "Banarasi Crepe", 15450.00, null,
                Arrays.asList("/media/uploads/trending-black-1.jpg", "/media/uploads/trending-black-back.jpg"),
                Arrays.asList("/media/uploads/trending-black-walk.mp4"),
                "pure-banarasi-crepe-saree-psjv281-black", "trending"));

        // 2. Example using Production Storage Approach (Absolute Cloud URLs)
        products.add(p("SOP640", "MYSORE CREPE SOP640", "-", "Mysore Crepe", 1950.00, 2650.00,
                Arrays.asList("https://unsplash.com"),
                Collections.emptyList(),
                "sop640", "hot-deals"));
    }


    public List<Product> findAll() { return products; }
    public List<Collection> findCollections() { return collections; }
    public List<Product> findTrending() { return findByCollection("trending"); }
    public List<Product> findHotDeals() { return findByCollection("hot-deals"); }
    public List<Product> findFlashSale() { return findByCollection("flash-sale"); }
    public List<Product> findNewLaunches() { return products.stream().limit(4).collect(Collectors.toList()); }
    public List<Product> findSaleProducts() { return products.stream().filter(p -> p.getCompareAtPrice() != null).collect(Collectors.toList()); }

    public List<Product> findByCollection(String collection) {
        List<Product> directMatches = products.stream().filter(pr -> pr.getCollection().equalsIgnoreCase(collection)).collect(Collectors.toList());
        if (!directMatches.isEmpty()) return directMatches;
        String normalized = collection.toLowerCase(Locale.ROOT);
        return products.stream().filter(p -> p.getFabric().toLowerCase(Locale.ROOT).contains(normalized) || belongsToDerivedCollection(p, normalized)).collect(Collectors.toList());
    }

    public Optional<Product> findBySlug(String slug) { return products.stream().filter(pr -> pr.getSlug().equals(slug)).findFirst(); }
    public List<Product> search(String query) {
        if (query == null || query.trim().isEmpty()) return products;
        String q = query.toLowerCase(Locale.ROOT);
        return products.stream().filter(p -> p.getName().toLowerCase().contains(q) || p.getFabric().toLowerCase().contains(q)).collect(Collectors.toList());
    }

    private boolean belongsToDerivedCollection(Product product, String collection) {
        if (collection.startsWith("under-")) {
            try {
                double maxPrice = Double.parseDouble(collection.replace("under-", ""));
                return product.getPrice().doubleValue() <= maxPrice;
            } catch (NumberFormatException e) { return false; }
        }
        return false;
    }
}

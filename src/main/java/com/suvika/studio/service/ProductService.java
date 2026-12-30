package com.suvika.studio.service;

import com.suvika.studio.model.Collection;
import com.suvika.studio.model.Product;
import com.suvika.studio.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Hardcoded collections can remain as static navigation categories
    private final List<Collection> collections = new ArrayList<>();

    public ProductService() {
        seedCollections();
    }

    private void seedCollections() {
        collections.add(new Collection("festival-sales", "Festival Sales", "/images/collections/festival-sales.jpg"));
        collections.add(new Collection("tusser", "Tusser", "/images/collections/tusser.jpg"));
        collections.add(new Collection("linens", "Linens", "/images/collections/linens.jpg"));
        collections.add(new Collection("tissue", "Tissue", "/images/collections/tissue.jpg"));
        collections.add(new Collection("satin-crepe", "Satin Crepe", "/images/collections/satin-crepe.jpg"));
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Collection> findCollections() {
        return collections;
    }

    public List<Product> findTrending() {
        return findByCollection("trending");
    }

    public List<Product> findHotDeals() {
        return findByCollection("hot-deals");
    }

    public List<Product> findFlashSale() {
        return findByCollection("flash-sale");
    }

    public List<Product> findNewLaunches() {
        return productRepository.findAll().stream().limit(4).collect(Collectors.toList());
    }

    public List<Product> findSaleProducts() {
        return productRepository.findAll().stream()
                .filter(p -> p.getOriginalPrice() != null)
                .collect(Collectors.toList());
    }

    public List<Product> findByCollection(String collection) {
        List<Product> allProducts = productRepository.findAll();
        List<Product> directMatches = allProducts.stream()
                .filter(pr -> pr.getCategory() != null && pr.getCategory().equalsIgnoreCase(collection))
                .collect(Collectors.toList());

        if (!directMatches.isEmpty()) return directMatches;

        String normalized = collection.toLowerCase(Locale.ROOT);
        return allProducts.stream()
                .filter(p -> (p.getMaterial() != null && p.getMaterial().toLowerCase(Locale.ROOT).contains(normalized))
                        || belongsToDerivedCollection(p, normalized))
                .collect(Collectors.toList());
    }

    public Optional<Product> findBySlug(String slug) {
        return productRepository.findAll().stream()
                .filter(pr -> pr.getSlug() != null && pr.getSlug().equals(slug))
                .findFirst();
    }

    public Optional<Product> findBySlugOrId(String key) {
        return findBySlug(key).or(() -> key.matches("\\d{1,18}")
                ? productRepository.findById(Long.parseLong(key))
                : Optional.empty());
    }

    public List<Product> search(String query) {
        List<Product> allProducts = productRepository.findAll();
        if (query == null || query.trim().isEmpty()) return allProducts;

        String q = query.toLowerCase(Locale.ROOT);
        return allProducts.stream()
                .filter(p -> (p.getName() != null && p.getName().toLowerCase().contains(q))
                        || (p.getMaterial() != null && p.getMaterial().toLowerCase().contains(q)))
                .collect(Collectors.toList());
    }

    private boolean belongsToDerivedCollection(Product product, String collection) {
        if (collection.startsWith("under-")) {
            try {
                double maxPrice = Double.parseDouble(collection.replace("under-", ""));
                return product.getPrice() != null && product.getPrice().doubleValue() <= maxPrice;
            } catch (NumberFormatException e) { return false; }
        }
        return false;
    }
}
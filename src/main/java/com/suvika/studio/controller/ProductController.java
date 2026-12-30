package com.suvika.studio.controller;

import com.suvika.studio.model.Product;
import com.suvika.studio.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) { this.productService = productService; }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getProducts(@RequestParam(name = "collection", required = false) String collection) {
        List<Product> products = (collection == null || collection.trim().isEmpty()) ? productService.findAll() : productService.findByCollection(collection);
        Map<String, Object> res = new HashMap<>();
        res.put("products", products);
        res.put("activeCollection", collection);
        res.put("collections", productService.findCollections());
        return ResponseEntity.ok(res);
    }

    @GetMapping("/collections/{slug}")
    public ResponseEntity<Map<String, Object>> getProductsByCollectionSlug(@PathVariable("slug") String slug) {
        Map<String, Object> res = new HashMap<>();
        res.put("products", productService.findByCollection(slug));
        res.put("activeCollection", slug);
        res.put("collections", productService.findCollections());
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{slug}")
    public ResponseEntity<Product> getProductBySlug(@PathVariable("slug") String slug) {
        Product p = productService.findBySlugOrId(slug).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found: " + slug));
        return ResponseEntity.ok(p);
    }
}

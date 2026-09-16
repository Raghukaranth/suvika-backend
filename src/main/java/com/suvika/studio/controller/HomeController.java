package com.suvika.studio.controller;

import com.suvika.studio.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class HomeController {
    private final ProductService productService;
    public HomeController(ProductService productService) { this.productService = productService; }

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> getHomeDashboardData() {
        Map<String, Object> data = new HashMap<>();
        data.put("collections", productService.findCollections());
        data.put("trending", productService.findTrending());
        data.put("hotDeals", productService.findHotDeals());
        data.put("flashSale", productService.findFlashSale());
        return ResponseEntity.ok(data);
    }

    @GetMapping("/collections")
    public ResponseEntity<Map<String, Object>> getAllCollectionsData() {
        Map<String, Object> data = new HashMap<>();
        data.put("collections", productService.findCollections());
        data.put("featuredProducts", productService.findNewLaunches());
        return ResponseEntity.ok(data);
    }

    @GetMapping("/collections/sale")
    public ResponseEntity<Map<String, Object>> getSaleData() {
        Map<String, Object> data = new HashMap<>();
        data.put("products", productService.findSaleProducts());
        return ResponseEntity.ok(data);
    }

    @GetMapping("/collections/new-launch")
    public ResponseEntity<Map<String, Object>> getNewLaunchData() {
        Map<String, Object> data = new HashMap<>();
        data.put("products", productService.findNewLaunches());
        return ResponseEntity.ok(data);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> executeSearch(@RequestParam(required = false) String q) {
        Map<String, Object> data = new HashMap<>();
        data.put("products", productService.search(q));
        data.put("collections", productService.findCollections());
        data.put("searchQuery", q);
        return ResponseEntity.ok(data);
    }
}

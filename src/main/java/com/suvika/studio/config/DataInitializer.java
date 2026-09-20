package com.suvika.studio.config;

import com.suvika.studio.model.Product;
import com.suvika.studio.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                // Product 1
                Product p1 = new Product();
                p1.setSku("PSJV281");
                p1.setName("PURE BANARASI CREPE SAREE");
                p1.setColor("BLACK");
                p1.setMaterial("Banarasi Crepe");
                p1.setPrice(BigDecimal.valueOf(15450.00));
                p1.setOriginalPrice(null);

                // ---> ADD YOUR IMAGE PATHS HERE <---
                p1.setImageUrls(Arrays.asList(
                        "/media/uploads/trending-black-1.jpg"
                ));

                p1.setVideos(Arrays.asList("/media/uploads/trending-black-walk.mp4"));
                p1.setSlug("pure-banarasi-crepe-saree-psjv281-black");
                p1.setCategory("trending");
                p1.setInStock(true);
                productRepository.save(p1);

                // Product 2
                Product p2 = new Product();
                p2.setSku("SOP640");
                p2.setName("MYSORE CREPE SOP640");
                p2.setColor("-");
                p2.setMaterial("Mysore Crepe");
                p2.setPrice(BigDecimal.valueOf(1950.00));
                p2.setOriginalPrice(BigDecimal.valueOf(2650.00));
                p2.setImageUrls(Arrays.asList("https://images.unsplash.com/...")); // or leave empty / add placeholder
                p2.setVideos(Collections.emptyList());
                p2.setSlug("sop640");
                p2.setCategory("hot-deals");
                p2.setInStock(true);
                productRepository.save(p2);

                System.out.println("--> Sample products and images successfully seeded into H2 Database!");
            }
        };
    }
}
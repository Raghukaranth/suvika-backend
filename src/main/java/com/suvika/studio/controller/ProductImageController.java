package com.suvika.studio.controller;

import com.suvika.studio.model.Product;
import com.suvika.studio.repository.ProductRepository; // Adjust to your actual repository/service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductImageController {

    @Autowired
    private ProductRepository productRepository; // Use your ProductService if you have one

    @PostMapping("/{id}/images")
    public ResponseEntity<Product> uploadProductImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        try {
            // 1. Fetch the product from the database
            Product product = productRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // 2. Ensure the upload directory exists
            String uploadDir = "suvika-media-upload";
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 3. Generate a unique filename to prevent overwriting
            String extension = switch (String.valueOf(file.getContentType())) {
                case "image/jpeg" -> ".jpg";
                case "image/png" -> ".png";
                case "image/webp" -> ".webp";
                default -> null;
            };
            if (extension == null) {
                return ResponseEntity.badRequest().build();
            }
            String uniqueFileName = UUID.randomUUID() + extension;
            Path filePath = uploadPath.resolve(uniqueFileName);

            // 4. Save the physical file to the suvika-media-upload folder
            Files.copy(file.getInputStream(), filePath);

            // 5. Generate the URL and save it to the product's database record
            String imageUrl = "/media/uploads/" + uniqueFileName;
            product.getImageUrls().add(imageUrl);

            // 6. Save back to the database
            Product savedProduct = productRepository.save(product);

            return ResponseEntity.ok(savedProduct);

        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
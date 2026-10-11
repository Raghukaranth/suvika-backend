package com.suvika.studio.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 1. Locate the folder exactly inside your product-service working directory
        File uploadDir = new File("product-service/suvika-media-upload");

        // 2. Convert to an absolute URI string (This handles 'file:///' and disk letters automatically)
        String resourceLocation = uploadDir.getAbsoluteFile().toURI().toString();

        System.out.println("======================================================");
        System.out.println("RESOLVED ABSOLUTE PATH: " + resourceLocation);
        System.out.println("======================================================");

        // 3. Bind the resource handler
        registry.addResourceHandler("/media/uploads/**")
                .addResourceLocations(resourceLocation);
    }
}

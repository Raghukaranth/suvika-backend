package com.suvika.studio.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;
@Configuration
public class MediaStorageConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Automatically translates absolute local path mappings into a public URL route
        String uploadDir = Paths.get("suvika-media-upload").toAbsolutePath().toUri().toString();
        registry.addResourceHandler("/media/uploads/**")
                .addResourceLocations(uploadDir);
    }
}

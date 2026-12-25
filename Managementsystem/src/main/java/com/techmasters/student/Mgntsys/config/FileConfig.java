package com.techmasters.student.Mgntsys.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Paths;

@Configuration
public class FileConfig implements WebMvcConfigurer {
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadsPath = Paths.get("uploads").toAbsolutePath().toUri().toString();
        String resumesPath = Paths.get("resumes").toAbsolutePath().toUri().toString();

        registry.addResourceHandler("/uploads/**").addResourceLocations(uploadsPath);
        registry.addResourceHandler("/resumes/**").addResourceLocations(resumesPath);
    }
}

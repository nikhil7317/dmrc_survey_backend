package com.ofcsurvey.ofcsurvey.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Absolute path to "assets" folder (created in project root)
        String assetsPath = Paths.get("assets").toAbsolutePath().toUri().toString();

        registry.addResourceHandler("/assets/**")
                .addResourceLocations(assetsPath);
    }
}
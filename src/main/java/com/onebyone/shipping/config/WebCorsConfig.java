package com.onebyone.shipping.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebCorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")// semua endpoint
            .allowedOriginPatterns("*")      // semua origin diizinkan
            .allowedMethods("*")             // semua method: GET, POST, PUT, DELETE, dll
            .allowedHeaders("*")             // semua header diizinkan
            .allowCredentials(false)         // kalau perlu cookie/auth, ubah ke true
            .maxAge(3600);                   // cache preflight 1 jam
    }
}

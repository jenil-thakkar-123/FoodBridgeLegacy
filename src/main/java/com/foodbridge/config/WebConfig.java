package com.foodbridge.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
@EnableWebMvc
@ComponentScan(basePackages = {
        "com.foodbridge.controller",
        "com.foodbridge.exception",
        "com.foodbridge.filter"
})
public class WebConfig implements WebMvcConfigurer {

    // 1. Configure CORS (Allows React/Angular to talk to this API)
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:3000", "http://localhost:4200", "http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    // 2. Configure JSON Handling (Jackson)
    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(jsonConverter());
    }

    @Bean
    public MappingJackson2HttpMessageConverter jsonConverter() {
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
        converter.setObjectMapper(objectMapper());
        return converter;
    }

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // Enable Java 8 Date/Time support (LocalDateTime)
        mapper.registerModule(new JavaTimeModule());
        // Return dates as ISO strings (e.g., "2024-01-01T10:00:00") instead of array numbers
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
 // ADD THIS METHOD:
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Map /css/** to src/main/webapp/css/
        registry.addResourceHandler("/css/**")
                .addResourceLocations("/css/");

        // Map /js/** to src/main/webapp/js/
        registry.addResourceHandler("/js/**")
                .addResourceLocations("/js/");

        // Map /images/** to src/main/webapp/images/
        registry.addResourceHandler("/images/**")
                .addResourceLocations("/images/");
    }
}
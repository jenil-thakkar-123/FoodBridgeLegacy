package com.foodbridge.config;

import jakarta.servlet.FilterRegistration;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.filter.DelegatingFilterProxy;
import org.springframework.web.servlet.DispatcherServlet;

public class WebAppInitializer implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        // 1. Root Context (Services, DAOs, etc.)
        AnnotationConfigWebApplicationContext rootContext = new AnnotationConfigWebApplicationContext();
        rootContext.register(AppConfig.class);
        servletContext.addListener(new ContextLoaderListener(rootContext));

        // 2. API Dispatcher - Handles /api/* requests (JSON)
        AnnotationConfigWebApplicationContext apiContext = new AnnotationConfigWebApplicationContext();
        apiContext.register(WebConfig.class);
        
        ServletRegistration.Dynamic apiDispatcher = servletContext.addServlet(
                "apiDispatcher", 
                new DispatcherServlet(apiContext)
        );
        apiDispatcher.setLoadOnStartup(1);
        apiDispatcher.addMapping("/api/*");

        // 3. Page Dispatcher - Handles all other requests (JSP)
        AnnotationConfigWebApplicationContext pageContext = new AnnotationConfigWebApplicationContext();
        pageContext.register(WebConfig.class, ViewConfig.class);
        
        ServletRegistration.Dynamic pageDispatcher = servletContext.addServlet(
                "pageDispatcher", 
                new DispatcherServlet(pageContext)
        );
        pageDispatcher.setLoadOnStartup(2);
        pageDispatcher.addMapping("/");

        // 4. Character Encoding Filter (UTF-8)
        FilterRegistration.Dynamic encodingFilter = servletContext.addFilter(
                "encodingFilter",
                new CharacterEncodingFilter()
        );
        encodingFilter.setInitParameter("encoding", "UTF-8");
        encodingFilter.setInitParameter("forceEncoding", "true");
        encodingFilter.addMappingForUrlPatterns(null, false, "/*");

        // 5. JWT Auth Filter (Only for /api/*)
        FilterRegistration.Dynamic jwtFilter = servletContext.addFilter(
                "jwtAuthFilter",
                new DelegatingFilterProxy("jwtAuthFilter")
        );
        jwtFilter.addMappingForUrlPatterns(null, false, "/api/*");

        System.out.println(">>> FOOD BRIDGE APPLICATION INITIALIZED <<<");
        System.out.println(">>> API Endpoints: /api/*");
        System.out.println(">>> JSP Pages: /");
    }
}
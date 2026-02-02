package com.foodbridge.filter;

import com.foodbridge.service.JwtService;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component("jwtAuthFilter")   // <-- IMPORTANT: name must match DelegatingFilterProxy
public class JwtAuthFilter implements Filter {

    @Autowired
    private JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpReq  = (HttpServletRequest) request;
        HttpServletResponse httpRes = (HttpServletResponse) response;

        String contextPath = httpReq.getContextPath();        // e.g. /food-bridge
        String uri         = httpReq.getRequestURI();         // e.g. /food-bridge/api/auth/login
        String path        = uri.substring(contextPath.length()); // e.g. /api/auth/login
        String method      = httpReq.getMethod();

        // Allow preflight CORS requests
        if ("OPTIONS".equalsIgnoreCase(method)) {
            chain.doFilter(request, response);
            return;
        }

     // Public endpoints (no auth required)
        if (path.startsWith("/api/auth/register") || 
            path.startsWith("/api/auth/login") || 
            path.startsWith("/api/health") ||
            path.startsWith("/api/statistics/public")) {
            chain.doFilter(request, response);
            return;
        }

        // For all other /api/** endpoints, require JWT
        String authHeader = httpReq.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            sendUnauthorized(httpRes, "Missing or invalid Authorization header");
            return;
        }

        String token = authHeader.substring(7); // after "Bearer "

        try {
            String email = jwtService.extractEmail(token);

            if (jwtService.isTokenExpired(token)) {
                sendUnauthorized(httpRes, "Token has expired");
                return;
            }

            Long userId = jwtService.extractUserId(token);
            String role = jwtService.extractRole(token);

            httpReq.setAttribute("currentUserId", userId);
            httpReq.setAttribute("currentUserEmail", email);
            httpReq.setAttribute("currentUserRole", role);

            chain.doFilter(request, response);
        } catch (Exception ex) {
            ex.printStackTrace();
            sendUnauthorized(httpRes, "Invalid token");
        }
    }

    private void sendUnauthorized(HttpServletResponse httpRes, String message) throws IOException {
        httpRes.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        httpRes.setContentType("application/json");
        String body = "{ \"success\": false, \"message\": \"" + message.replace("\"", "\\\"") + "\" }";
        httpRes.getWriter().write(body);
    }
}
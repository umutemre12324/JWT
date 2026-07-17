package com.example.Starter.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthocantitationFilter extends OncePerRequestFilter {
        
    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) 
    throws ServletException, IOException {
        
        String header = request.getHeader("Authorization");
        String requestURI = request.getRequestURI();

        // ✅ REGISTER ve LOGIN isteklerini FİLTRELEME!
        if (requestURI.contains("/register") || requestURI.contains("/authenticate")) {
            filterChain.doFilter(request, response);
            return;
        }

        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = header.substring(7);
        
        try {
            String username = jwtService.getUsernameByToken(token);
            
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                if (userDetails != null && !jwtService.tokenExpired(token)) {
                    UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(
                            userDetails,  // ← username değil, userDetails!
                            null,
                            userDetails.getAuthorities()
                        );
                    authenticationToken.setDetails(request);
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
        } catch (ExpiredJwtException e) {
            System.out.println("Token süresi dolmuştur: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Genel bir hata oluştu: " + e.getMessage());
        }
        
        filterChain.doFilter(request, response);
    }
}
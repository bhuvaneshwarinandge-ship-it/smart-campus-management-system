package com.techmasters.student.Mgntsys.config;

import com.techmasters.student.Mgntsys.services.CustomUserDetailsService;
import io.jsonwebtoken.JwtException; // Import the base exception

import jakarta.servlet.*;
import jakarta.servlet.http.*;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthFilter(JwtService jwtService,
                         CustomUserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        String auth = request.getHeader("Authorization");
        String username = null;
        String token = null; // Initialize token to null

        if (auth != null && auth.startsWith("Bearer ")) {
            token = auth.substring(7);

            // 👇 FIX: Wrap parsing in try-catch to handle MalformedJwtException
            try {
                username = jwtService.extractUsername(token);
            } catch (JwtException e) {
                // If token is invalid (like MalformedJwtException),
                // we set token and username to null and let the chain continue
                // which results in the request being rejected by Spring Security
                // later if it's a protected endpoint.
                token = null; 
                username = null;
            }
        }

        // Only proceed if a valid username was extracted AND the user is not already authenticated
        if (username != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            var userDetails = userDetailsService.loadUserByUsername(username);

            // Re-check token for null in case the try-catch block failed it
            if (token != null && jwtService.isValid(token, username)) {

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        chain.doFilter(request, response);
    }
}
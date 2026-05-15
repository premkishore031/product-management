package com.product_management.config;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;
 
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        
        String path = request.getServletPath();
        System.out.println("path::"+path);

//        if (path.startsWith("/oauth2") ||
//        	    path.startsWith("/login/oauth2") ||
//        	    path.startsWith("/login") ||
//        	    path.startsWith("/auth") ||
//        	    path.startsWith("/error") ||
//        	    path.startsWith("/.well-known")) {
//        	    filterChain.doFilter(request, response);
//        	    return;
//        	}

        String token = null;
        String username = null;

        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
                username = jwtUtil.extractUsername(token); // may throw exception
            }

            if (username != null && jwtUtil.validateToken(token)) {
            	String role =
            		    jwtUtil.extractRole(token);
            	List<SimpleGrantedAuthority> authorities =
            		    List.of(
            		        new SimpleGrantedAuthority(
            		            "ROLE_" + role
            		        )
            		    );
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(username, null, authorities);

                SecurityContextHolder.getContext().setAuthentication(auth);
            }

        } catch (io.jsonwebtoken.ExpiredJwtException e) {
            // 🔥 TOKEN EXPIRED → RETURN 401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token expired");
            return;
        } catch (Exception e) {
            // 🔥 INVALID TOKEN
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid token");
            return;
        }
        

        filterChain.doFilter(request, response);
    }
}
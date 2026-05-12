package com.product_management.authcontroller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.product_management.config.JwtUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuth2LoginSuccessHandler
        implements AuthenticationSuccessHandler {

    @Autowired
    private JwtUtil jwtUtil;
    
    @Value("${frontend.url}")
    private String frontendUrl;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        // ✅ Google User Details
        OAuth2User oauthUser =
                (OAuth2User) authentication.getPrincipal();

        // email from Google
        String email =
                oauthUser.getAttribute("email");

        System.out.println("Google Email :: " + email);

        // ✅ ROLE
        String role = "USER";
        // ✅ Generate JWT Tokens
        String accessToken =
                jwtUtil.generateAccessToken(email,role);

        String refreshToken =
                jwtUtil.generateRefreshToken(email,role);

        System.out.println("Access Token :: " + accessToken);
        System.out.println("Refresh Token :: " + refreshToken);
        
        
        System.out.println("frontendUrl::"+frontendUrl);
        
        int port = request.getServerPort();
        System.out.println("port::"+port);
        

        // ✅ Redirect React Frontend with Tokens
        String redirectUrl =
        		frontendUrl+"/dashboard"
                + "?accessToken="
                + URLEncoder.encode(
                        accessToken,
                        StandardCharsets.UTF_8)
                + "&refreshToken="
                + URLEncoder.encode(
                        refreshToken,
                        StandardCharsets.UTF_8);

        response.sendRedirect(redirectUrl);
    }
}
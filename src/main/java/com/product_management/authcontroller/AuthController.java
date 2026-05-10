package com.product_management.authcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.product_management.config.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        // DEMO only (replace with DB validation)
        if ("admin".equals(request.getUsername()) &&
            "admin@123".equals(request.getPassword())) {
        	
        	System.out.println("userName::"+request.getUsername());
        	System.out.println("password::"+request.getPassword());
        	
        	 // ✅ ROLE
            String role = "ADMIN";


        	String accessToken = jwtUtil.generateAccessToken(request.getUsername(),role);
        	String refreshToken = jwtUtil.generateRefreshToken(request.getUsername(),role);

        	System.out.println("accessToken::"+accessToken);
        	System.out.println("refreshToken::"+refreshToken);
        	return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));

            
        }

        return ResponseEntity.status(401).body("Invalid credentials");
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest request) {

        String refreshToken = request.getRefreshToken();

        if (!jwtUtil.validateToken(refreshToken)) {
            return ResponseEntity.status(401).body("Invalid refresh token");
        }

        String username = jwtUtil.extractUsername(refreshToken);
        System.out.println("refresh username::"+username);
        
        // ✅ ROLE
        String role =jwtUtil.extractRole(refreshToken);
        System.out.println("refresh userRole::"+role);
        String newAccessToken = jwtUtil.generateAccessToken(username,role);

        // Optionally rotate refresh token (advanced)
        // String newRefreshToken = jwtUtil.generateRefreshToken(username);

        return ResponseEntity.ok(new AuthResponse(newAccessToken, refreshToken));
    }

}

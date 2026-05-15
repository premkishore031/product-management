package com.product_management.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.product_management.authcontroller.OAuth2LoginSuccessHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;
    
    @Autowired
    private OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler; 

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	System.out.println("http::"+http);
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})
            .authorizeHttpRequests(auth -> auth
            		//PUBLIC
                .requestMatchers("/auth/**").permitAll()
                .requestMatchers("/api/auth/**","/oauth2/**",
                        "/login/**").permitAll()
                // ADMIN ONLY
                .requestMatchers(HttpMethod.POST,"/api/products/add")
                .hasRole("ADMIN")
                .requestMatchers(
                        HttpMethod.DELETE,
                        "/api/products/**"
                    ).hasRole("ADMIN")

                //USER+ADMIN
                .requestMatchers(HttpMethod.GET,"/api/products/view")
                .hasAnyRole("ADMIN", "USER")
                .anyRequest().authenticated()
            )
            .oauth2Login(oauth -> oauth
            	    .successHandler(
            	        oAuth2LoginSuccessHandler
            	    )
            	)
            .sessionManagement(sess ->
            sess.sessionCreationPolicy(
                    SessionCreationPolicy.IF_REQUIRED
                )
            );
        System.out.println("jwtFilter::"+jwtFilter);

        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("*"));
        config.setAllowedMethods(List.of("*"));
        config.setAllowedHeaders(List.of("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}

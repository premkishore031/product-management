package com.product_management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

	@Override
	 public void addCorsMappings(CorsRegistry registry) {
		System.out.println("registry::"+registry);
        registry.addMapping("/**")
//                .allowedOrigins(
//                        "http://localhost:5173",
//                        "http://localhost:3000",
//                        "http://192.168.0.100:3000"
//                )
        		.allowedOrigins("*")
        		.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
        		.allowedHeaders("*");
//                .allowCredentials(true);
    }
//		@Bean
//	    public WebMvcConfigurer corsConfigurer() {
//	        return new WebMvcConfigurer() {
//	            @Override
//	            public void addCorsMappings(CorsRegistry registry) {
//	                registry.addMapping("/**")
//	                        .allowedOrigins("http://localhost:5173")
//	                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
//	                        .allowedHeaders("*");
//	            }
//	        };
//	    }
}

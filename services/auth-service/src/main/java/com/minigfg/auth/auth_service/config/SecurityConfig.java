package com.minigfg.auth.auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	 http
         .csrf(csrf -> csrf.disable())
         .authorizeHttpRequests(auth -> auth
             .requestMatchers("/api/auth/**").permitAll() // Allow auth endpoints
             .anyRequest().authenticated()
         )
         .formLogin(form -> form.disable()) // Disable form login
         .httpBasic(basic -> basic.disable()) // Disable basic auth
         .logout(logout -> logout.disable()) // Disable logout handling
         .securityContext(securityContext -> securityContext.disable()) // Disable context auto-load
         .sessionManagement(session -> session.disable()); // Stateless (JWT only)

     return http.build();
    }
}

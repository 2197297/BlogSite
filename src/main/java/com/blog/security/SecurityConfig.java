
package com.blog.security;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

private final JwtAuthenticationFilter jwtAuthenticationFilter;

 @Bean
 public SecurityFilterChain security(HttpSecurity http) throws Exception {

  http.csrf(csrf -> csrf.disable())
   .authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/v1.0/blogsite/login/**").permitAll()
    .requestMatchers("/api/v1.0/blogsite/blogs/info/**").permitAll()
    .requestMatchers("/api/v1.0/blogsite/user/getall").permitAll()
    .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
    .anyRequest().authenticated());
  
  http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
  return http.build();
 }
}

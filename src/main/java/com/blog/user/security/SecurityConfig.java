
package com.blog.user.security;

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
    .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
    .requestMatchers("/api/v1.0/blogsite/user/register").permitAll()
    .anyRequest().authenticated());
  http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
  return http.build();
 }
}

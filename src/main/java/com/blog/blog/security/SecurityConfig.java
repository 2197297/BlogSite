
package com.blog.blog.security;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

 @Bean
 public SecurityWebFilterChain security(ServerHttpSecurity http) throws Exception {

  http.csrf(csrf -> csrf.disable()).authorizeExchange(auth -> auth
    .pathMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
    .anyExchange().permitAll());
  return http.build();
 }
}

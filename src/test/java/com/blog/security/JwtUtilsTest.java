package com.blog.security;


import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JwtUtilsTest {

    private JwtUtils jwtUtils;

    @BeforeEach
    void setUp() {
        jwtUtils = new JwtUtils();
    }

    @Test
    void generateToken_ShouldContainCorrectUsername() {
        String username = "testUser";
        String token = jwtUtils.generateToken(username);
        String extractedUsername = jwtUtils.getUserNameFromToken(token);
        assertThat(extractedUsername).isEqualTo(username);
    }

    @Test
    void validateToken_ShouldReturnTrueForValidToken() {
        String token = jwtUtils.generateToken("validUser");
        boolean isValid = jwtUtils.validateToken(token);
        assertThat(isValid).isTrue();
    }

    @Test
    void validateToken_ShouldReturnFalseForTamperedToken() {
        String token = jwtUtils.generateToken("validUser");
        String tamperedToken = token + "extra";
        boolean isValid = jwtUtils.validateToken(tamperedToken);
        assertThat(isValid).isFalse();
    }

    @Test
    void getUserNameFromToken_ShouldReturnCorrectSubject() {
        String username = "anotherUser";
        String token = jwtUtils.generateToken(username);
        String extractedUsername = jwtUtils.getUserNameFromToken(token);
        assertThat(extractedUsername).isEqualTo(username);
    }
}


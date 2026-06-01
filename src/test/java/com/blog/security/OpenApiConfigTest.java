package com.blog.security;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.blog.config.OpenApiConfig;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

public class OpenApiConfigTest {

    private OpenApiConfig openApiConfig;

    @BeforeEach
    void setUp() {
        openApiConfig = new OpenApiConfig();
    }

    @Test
    void openApiBean_ShouldContainInfo() {
        OpenAPI openAPI = openApiConfig.api();

        Info info = openAPI.getInfo();
        assertThat(info).isNotNull();
        assertThat(info.getTitle()).isNotBlank();
    }

    @Test
    void openApiBean_ShouldContainSecurityScheme() {
        OpenAPI openAPI = openApiConfig.api();

        SecurityScheme scheme = openAPI.getComponents()
                                       .getSecuritySchemes()
                                       .get("bearerAuth");
        assertThat(scheme).isNotNull();
        assertThat(scheme.getType()).isEqualTo(SecurityScheme.Type.HTTP);
        assertThat(scheme.getScheme()).isEqualTo("bearer ");
        assertThat(scheme.getBearerFormat()).isEqualTo("JWT");
    }

    @Test
    void openApiBean_ShouldContainSecurityRequirement() {
        OpenAPI openAPI = openApiConfig.api();

        SecurityRequirement requirement = openAPI.getSecurity().get(0);
        assertThat(requirement).isNotNull();
        assertThat(requirement.containsKey("bearerAuth")).isTrue();
    }
}


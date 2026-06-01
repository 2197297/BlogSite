
package com.blog.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {
	
final String securitySchemaNme = "bearerAuth";

 @Bean
 public OpenAPI api() {
  return new OpenAPI()
   .info(new Info()
   .title("Blog Site APIs")
   .version("1.0"))
   .addSecurityItem(new SecurityRequirement().addList(securitySchemaNme))
   .components(new Components().addSecuritySchemes(securitySchemaNme,
		   new SecurityScheme()
		   .name(securitySchemaNme)
		   .type(SecurityScheme.Type.HTTP)
		   .scheme("bearer ")
		   .bearerFormat("JWT")));
  }
}

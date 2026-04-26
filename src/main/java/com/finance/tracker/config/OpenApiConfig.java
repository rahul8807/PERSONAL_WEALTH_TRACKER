package com.finance.tracker.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
  private static final String SECURITY_SCHEME_NAME = "basicAuth";

  @Bean
  public OpenAPI personalWealthTrackerOpenAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("Personal Wealth Tracker API")
            .description("API documentation for Personal Wealth Tracker")
            .version("v1")
            .contact(new Contact().name("Personal Wealth Tracker Team"))
            .license(new License().name("Proprietary")))
        .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
        .components(new Components()
            .addSecuritySchemes(SECURITY_SCHEME_NAME,
                new SecurityScheme()
                    .name(SECURITY_SCHEME_NAME)
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("basic")));
  }
}

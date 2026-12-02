package com.flowmatrix.team.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI teamServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("FlowMatrix Team Service API")
                        .description("REST API for managing teams and team members")
                        .version("1.0.0"));
    }
}
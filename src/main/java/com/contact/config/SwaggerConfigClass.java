package com.contact.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfigClass {

    // 🔹 API General Info (Top section in Swagger UI)
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Contact Management Application API")
                        .version("1.0")
                        .description("Swagger documentation for Contact Management System")
                        .contact(new Contact()
                                .name("API Support Team")
                                .email("support@contactapp.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }

    // 🔹 Package Scanning Configuration
    @Bean
    public GroupedOpenApi contactApi() {
        return GroupedOpenApi.builder()
                .group("contact-management")
                .packagesToScan("com.contact.rest", "com.contact.service")
                .build();
    }
}

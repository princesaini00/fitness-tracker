package com.project.fitness.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                                    .title("Fitness Tracker API")
                                    .description("Fitness API")
                                    .version("1.0")
                                    .contact(new Contact()
                                                .email("princesaini2712@gmail.com")
                                                .name("Prince Saini")
                                                .url("www.princesaini.com"))
                                    .license(new License()
                                            .name("My Own Apache 2.0"))
        );
    }
}

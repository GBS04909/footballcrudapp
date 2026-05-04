package com.example.footballcrudapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerMethod;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Football Teams & Players API")
                        .version("1.0.0")
                        .description("REST API for managing football teams and players with CRUD operations")
                        )
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server")
                ));
    }

    // Adauga Accept-Language for each endpoint in Swagger UI
    @Bean
    public OperationCustomizer addAcceptLanguageHeader() {
        return (Operation operation, HandlerMethod handlerMethod) -> {
            operation.addParametersItem(
                new Parameter()
                    .in("header")
                    .name("Accept-Language")
                    .description("Response language: en (English), ro (Romanian), it (Italian)")
                    .required(false)
                    .schema(new Schema<String>()
                        .type("string")
                        ._enum(List.of("en", "ro", "it"))
                        ._default("en")
                    )
            );
            return operation;
        };
    }
}

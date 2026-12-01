package com.willyan.urlshortener.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(
    title = "URL Shortener API",
    version = "1.0.0",
    description = "API para encurtar URLs e redirecionar para os endereços originais."
))
public class OpenApiConfig {
}

package com.willyan.urlshortener.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record ShortenUrlRequest(
    @Schema(description = "URL original a ser encurtada", example = "https://www.example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    String url
) {}

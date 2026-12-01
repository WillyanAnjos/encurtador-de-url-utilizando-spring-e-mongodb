package com.willyan.urlshortener.controller.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record ShortenUrlResponse(
    @Schema(description = "URL encurtada", example = "http://localhost:8080/abc123")
    String url
) {

}

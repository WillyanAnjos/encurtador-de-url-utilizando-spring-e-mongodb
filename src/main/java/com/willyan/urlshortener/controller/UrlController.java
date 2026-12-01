package com.willyan.urlshortener.controller;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.willyan.urlshortener.controller.dto.ShortenUrlRequest;
import com.willyan.urlshortener.controller.dto.ShortenUrlResponse;
import com.willyan.urlshortener.service.UrlService;

import jakarta.servlet.http.HttpServletRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController 
@Tag(name = "URLs", description = "Encurtamento e redirecionamento de URLs")
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten-url")
    @Operation(summary = "Encurtar uma URL", description = "Cria uma URL curta com expiração configurada para um minuto.")
    @ApiResponse(responseCode = "200", description = "URL encurtada com sucesso")
    public ResponseEntity<ShortenUrlResponse> shortenUrl(
        @RequestBody ShortenUrlRequest request,
        HttpServletRequest servletRequest
    ) {
        var id = urlService.shortenUrl(request.url());

        var redirectUrl = servletRequest.getRequestURL().toString().replace("shorten-url", id);
        
        return ResponseEntity.ok(new ShortenUrlResponse(redirectUrl));
    }

    @GetMapping("{id}")
    @Operation(summary = "Redirecionar para a URL original")
    @ApiResponse(responseCode = "302", description = "Redirecionamento para a URL original",
        headers = @Header(name = "Location", description = "URL original", schema = @Schema(type = "string", format = "uri")),
        content = @Content)
    @ApiResponse(responseCode = "404", description = "URL não encontrada", content = @Content)
    public ResponseEntity<Void> redirect (
        @Parameter(description = "Identificador da URL encurtada", example = "abc123")
        @PathVariable ("id") String id
    ) {
        var url = urlService.findFullUrlById(id);

        if (url.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setLocation(URI.create(url.get()));

        return ResponseEntity.status(HttpStatus.FOUND).headers(headers).build();
    }
}

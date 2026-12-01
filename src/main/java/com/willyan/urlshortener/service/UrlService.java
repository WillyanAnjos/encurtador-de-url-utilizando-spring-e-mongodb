package com.willyan.urlshortener.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.stereotype.Service;

import com.willyan.urlshortener.entities.UrlEntity;
import com.willyan.urlshortener.repository.UrlRepository;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    public String shortenUrl(String fullUrl) {
        String id;
        do {
            id = RandomStringUtils.randomAlphanumeric(5, 10);
        } while (urlRepository.existsById(id));

        urlRepository.save(new UrlEntity(id, fullUrl, LocalDateTime.now().plusMinutes(1)));

        return id;
    }

    public Optional<String> findFullUrlById(String id) {
        return urlRepository.findById(id).map(UrlEntity::getFullUrl);
    }
}

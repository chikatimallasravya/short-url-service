package com.spring.shorturl.controller;

import com.spring.shorturl.dto.UrlRequest;
import com.spring.shorturl.dto.UrlResponse;
import com.spring.shorturl.entity.UrlMapping;
import com.spring.shorturl.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/api/url/shorten")
    public UrlResponse shortenUrl(
            @Valid @RequestBody UrlRequest request) {

        String shortUrl =
                urlService.generateShortUrl(request.getLongUrl());

        return new UrlResponse(shortUrl);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        UrlMapping mapping =
                urlService.getAndIncrement(shortCode);

        HttpHeaders headers = new HttpHeaders();

        headers.setLocation(
                URI.create(mapping.getLongUrl())
        );

        return new ResponseEntity<>(
                headers,
                HttpStatus.FOUND
        );
    }

    @GetMapping("/api/url/list")
    public List<UrlMapping> listAll() {
        return urlService.getAllMappings();
    }
}
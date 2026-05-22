package com.spring.shorturl.service;

import com.spring.shorturl.entity.UrlMapping;

import java.util.List;

public interface UrlService {

    String generateShortUrl(String longUrl);

    UrlMapping getAndIncrement(String shortCode);

    List<UrlMapping> getAllMappings();
}
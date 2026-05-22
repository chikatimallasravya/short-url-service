package com.spring.shorturl.service;

import com.spring.shorturl.entity.UrlMapping;
import com.spring.shorturl.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    private static final String BASE_URL =
            "http://localhost:8080/";

    private static final Random RANDOM = new Random();

    @Override
    public String generateShortUrl(String longUrl) {

        String shortCode = generateShortCode();

        while (urlRepository.findByShortCode(shortCode).isPresent()) {
            shortCode = generateShortCode();
        }

        UrlMapping mapping = UrlMapping.builder()
                .longUrl(longUrl)
                .shortCode(shortCode)
                .clickCount(0L)
                .build();

        urlRepository.save(mapping);

        return BASE_URL + shortCode;
    }

    @Override
    public UrlMapping getAndIncrement(String shortCode) {

        UrlMapping mapping = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new RuntimeException("Short URL not found"));

        Long currentCount = mapping.getClickCount();

        if (currentCount == null) {
            currentCount = 0L;
        }

        mapping.setClickCount(currentCount + 1);

        urlRepository.save(mapping);

        return mapping;
    }

    @Override
    public List<UrlMapping> getAllMappings() {
        return urlRepository.findAll();
    }

    private String generateShortCode() {

        String characters =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 6; i++) {

            sb.append(
                    characters.charAt(
                            RANDOM.nextInt(characters.length())
                    )
            );
        }

        return sb.toString();
    }
}
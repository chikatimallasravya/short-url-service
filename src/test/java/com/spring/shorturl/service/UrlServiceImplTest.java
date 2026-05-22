package com.spring.shorturl.service;

import com.spring.shorturl.entity.UrlMapping;
import com.spring.shorturl.repository.UrlRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UrlServiceTest {

    @Mock
    private UrlRepository urlRepository;

    @InjectMocks
    private UrlServiceImpl urlService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGenerateShortUrl() {

        String longUrl = "https://google.com";

        when(urlRepository.findByShortCode(anyString()))
                .thenReturn(Optional.empty());

        when(urlRepository.save(any(UrlMapping.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        String result = urlService.generateShortUrl(longUrl);

        assertNotNull(result);
        assertTrue(result.startsWith("http://localhost:8080/"));

        verify(urlRepository, times(1)).save(any(UrlMapping.class));
    }

    @Test
    void testGetAndIncrement() {

        UrlMapping mapping = UrlMapping.builder()
                .id(1L)
                .longUrl("https://google.com")
                .shortCode("abc123")
                .clickCount(5L)
                .build();

        when(urlRepository.findByShortCode("abc123"))
                .thenReturn(Optional.of(mapping));

        when(urlRepository.save(any(UrlMapping.class)))
                .thenReturn(mapping);

        UrlMapping result = urlService.getAndIncrement("abc123");

        assertEquals(6L, result.getClickCount());
    }
}
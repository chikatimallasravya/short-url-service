package com.spring.shorturl.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.shorturl.dto.UrlRequest;
import com.spring.shorturl.entity.UrlMapping;
import com.spring.shorturl.service.UrlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UrlController.class)
class UrlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UrlService urlService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testShortenUrl() throws Exception {

        UrlRequest request = new UrlRequest();
        request.setLongUrl("https://google.com");

        when(urlService.generateShortUrl("https://google.com"))
                .thenReturn("http://localhost:8080/abc123");

        mockMvc.perform(post("/api/url/shorten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortUrl")
                        .value("http://localhost:8080/abc123"));
    }

    @Test
    void testRedirect() throws Exception {

        UrlMapping mapping = UrlMapping.builder()
                .longUrl("https://google.com")
                .shortCode("abc123")
                .clickCount(1L)
                .build();

        when(urlService.getAndIncrement("abc123"))
                .thenReturn(mapping);

        mockMvc.perform(get("/abc123"))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", "https://google.com"));
    }

    @Test
    void testListAll() throws Exception {

        when(urlService.getAllMappings())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/url/list"))
                .andExpect(status().isOk());
    }
}
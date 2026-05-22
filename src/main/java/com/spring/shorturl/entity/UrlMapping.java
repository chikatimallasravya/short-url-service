package com.spring.shorturl.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "url_mapping")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UrlMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String longUrl;

    @Column(nullable = false, unique = true)
    private String shortCode;

    private Long clickCount;
}

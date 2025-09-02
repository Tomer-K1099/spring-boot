package com.example.spring_boot.model;

import java.time.LocalDateTime;
import java.util.UUID;
public record Book(
        UUID bookId,
        String bookName,
        String authorName,
        Integer numPages,
        String language,
        LocalDateTime addedAt,
        LocalDateTime updatedAt
        ) {}

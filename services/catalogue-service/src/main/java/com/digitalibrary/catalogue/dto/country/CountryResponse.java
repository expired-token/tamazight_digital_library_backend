package com.digitalibrary.catalogue.dto.country;

import java.time.Instant;

public record CountryResponse(
        Long id,
        String code,
        String value,
        String description,
        Instant createdAt,
        Instant updatedAt
) {}
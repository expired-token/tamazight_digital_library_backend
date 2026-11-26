package com.digitalibrary.catalogue.dto.country;

public record UpdateCountryRequest(
    String code,
    String value,
    String description
) {}

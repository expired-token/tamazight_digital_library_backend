package com.digitalibrary.catalogue.dto.country;

import jakarta.validation.constraints.NotBlank;

public record CreateCountryRequest(
        @NotBlank(message = "Code is required")
        String code,

        @NotBlank(message = "Value is required")
        String value,

        String description
) {}

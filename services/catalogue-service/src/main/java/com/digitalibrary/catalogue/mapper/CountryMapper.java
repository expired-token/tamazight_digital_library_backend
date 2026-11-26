package com.digitalibrary.catalogue.mapper;

import com.digitalibrary.catalogue.dto.country.CountryResponse;
import com.digitalibrary.catalogue.dto.country.CreateCountryRequest;
import com.digitalibrary.catalogue.dto.country.UpdateCountryRequest;
import com.digitalibrary.catalogue.entity.Country;
import org.springframework.stereotype.Component;

@Component
public class CountryMapper extends BaseMapper<Country, CreateCountryRequest, UpdateCountryRequest, CountryResponse> {

    @Override
    public Country createRequestToEntity(CreateCountryRequest dto) {
        Country entity = new Country();

        entity.setCode(dto.code());
        entity.setValue(dto.value());
        entity.setDescription(dto.description());

        return entity;
    }

    @Override
    public Country updateRequestToEntity(Country entity, UpdateCountryRequest dto) {

        if(dto.code() != null && !dto.code().isBlank()) {
            entity.setCode(dto.code());
        }
        if(dto.value() != null && !dto.value().isBlank()) {
            entity.setValue(dto.value());
        }
        if(dto.description() != null && !dto.description().isBlank()) {
            entity.setDescription(dto.description());
        }

        return entity;
    }

    @Override
    public CountryResponse toResponse(Country entity) {
        return new CountryResponse(
                entity.getId(),
                entity.getCode(),
                entity.getValue(),
                entity.getDescription(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}

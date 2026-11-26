package com.digitalibrary.catalogue.service.impl;

import com.digitalibrary.catalogue.dto.country.CountryResponse;
import com.digitalibrary.catalogue.dto.country.CreateCountryRequest;
import com.digitalibrary.catalogue.dto.country.UpdateCountryRequest;
import com.digitalibrary.catalogue.entity.Country;
import com.digitalibrary.catalogue.exception.RecordNotFoundException;
import com.digitalibrary.catalogue.exception.RequiredRequestParameterMissingException;
import com.digitalibrary.catalogue.mapper.CountryMapper;
import com.digitalibrary.catalogue.repository.ICountryRepository;
import com.digitalibrary.catalogue.service.ICountryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryServiceImpl implements ICountryService {

    private final ICountryRepository repository;
    private final CountryMapper mapper;

    public CountryServiceImpl(ICountryRepository countryRepository, CountryMapper countryMapper) {
        this.repository = countryRepository;
        this.mapper = countryMapper;
    }

    @Override
    public List<CountryResponse> searchAll() {
        List<Country> countryList = repository.findAll();
        return mapper.toResponseAll(countryList);
    }

    @Override
    public CountryResponse searchByCode(String code) {
        if(code.isBlank()) {
            throw new RequiredRequestParameterMissingException("A required parameter is missing");
        }

        Country entity = repository.findByCode(code).orElseThrow(() -> new RecordNotFoundException("Country with code '" + code + "' is not found"));

        return mapper.toResponse(entity);
    }

    @Override
    public CountryResponse create(CreateCountryRequest dto) {
        if(dto.code().isBlank() || dto.value().isBlank()) {
            throw new RequiredRequestParameterMissingException("Required parameter(s) are missing");
        }

        Country entity = repository.save(mapper.createRequestToEntity(dto));

        return mapper.toResponse(entity);
    }

    @Override
    public CountryResponse update(Long id, UpdateCountryRequest dto) {
        Country entity = repository.findById(id).orElseThrow(() -> new RecordNotFoundException("Country not found"));
        Country updated = repository.save(mapper.updateRequestToEntity(entity, dto));

        return mapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        if(!repository.existsById(id)) {
            throw new RecordNotFoundException("Country not found");
        }

        repository.deleteById(id);
    }
}

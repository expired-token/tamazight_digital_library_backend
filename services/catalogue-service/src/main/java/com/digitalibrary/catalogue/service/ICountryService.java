package com.digitalibrary.catalogue.service;

import com.digitalibrary.catalogue.dto.country.CountryResponse;
import com.digitalibrary.catalogue.dto.country.CreateCountryRequest;
import com.digitalibrary.catalogue.dto.country.UpdateCountryRequest;
import com.digitalibrary.catalogue.entity.Country;

public interface ICountryService extends IBaseService<Country, CreateCountryRequest, UpdateCountryRequest, CountryResponse> {}

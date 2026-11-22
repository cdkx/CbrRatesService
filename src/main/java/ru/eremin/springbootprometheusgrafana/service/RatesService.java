package ru.eremin.springbootprometheusgrafana.service;

import ru.eremin.springbootprometheusgrafana.model.dto.RateDto;

import java.time.LocalDate;
import java.util.List;


public interface RatesService {
    List<RateDto> getRates(String charCode, LocalDate dateFrom, LocalDate dateTo);
}

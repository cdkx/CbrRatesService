package ru.eremin.springbootprometheusgrafana.service;

import ru.eremin.springbootprometheusgrafana.model.Currency;

import java.time.LocalDate;


public interface RatesFetcherService {
    void fetchAndSaveDailyRates(LocalDate date);

    void fetchAndSaveDynamicRates(Currency currency, LocalDate dateFrom, LocalDate dateTo);

    void fetchAndSaveCurrencies();
}

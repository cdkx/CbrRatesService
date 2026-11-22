package ru.eremin.springbootprometheusgrafana.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ru.eremin.springbootprometheusgrafana.mapper.RateMapper;
import ru.eremin.springbootprometheusgrafana.model.Currency;
import ru.eremin.springbootprometheusgrafana.model.ExchangeRate;
import ru.eremin.springbootprometheusgrafana.model.dto.RateDto;
import ru.eremin.springbootprometheusgrafana.repository.CurrencyRepository;
import ru.eremin.springbootprometheusgrafana.repository.ExchangeRateRepository;
import ru.eremin.springbootprometheusgrafana.service.RatesFetcherService;
import ru.eremin.springbootprometheusgrafana.service.RatesService;

import java.time.LocalDate;
import java.util.List;


@Service
public class RatesServiceImpl implements RatesService {
    private static final Logger log = LoggerFactory.getLogger(RatesServiceImpl.class);
    private final CurrencyRepository currencyRepository;
    private final ExchangeRateRepository exchangeRateRepository;
    private final RateMapper rateMapper;
    private final RatesFetcherService ratesFetcherService;

    public RatesServiceImpl(CurrencyRepository currencyRepository,
                            ExchangeRateRepository exchangeRateRepository,
                            RateMapper rateMapper,
                            RatesFetcherService ratesFetcherService) {
        this.currencyRepository = currencyRepository;
        this.exchangeRateRepository = exchangeRateRepository;
        this.rateMapper = rateMapper;
        this.ratesFetcherService = ratesFetcherService;
    }

    @Override
    public List<RateDto> getRates(String charCode, LocalDate dateFrom, LocalDate dateTo) {
        Currency currency = currencyRepository.findByCharCode(charCode.toUpperCase())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Currency not found"));

        List<ExchangeRate> rates = exchangeRateRepository.findByCurrencyAndDateRangeWithCurrency(currency, dateFrom, dateTo);

        if (rates.isEmpty()) {
            try {
                ratesFetcherService.fetchAndSaveDynamicRates(currency, dateFrom, dateTo);
                rates = exchangeRateRepository.findByCurrencyAndDateRangeWithCurrency(currency, dateFrom, dateTo);
            } catch (Exception e) {
                log.error("Fallback Fetch failed", e);
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Cbr service is unavailable");
            }
        }

        return rateMapper.toDtoList(rates);
    }
}

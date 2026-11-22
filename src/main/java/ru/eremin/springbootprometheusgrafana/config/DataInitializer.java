package ru.eremin.springbootprometheusgrafana.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import ru.eremin.springbootprometheusgrafana.service.RatesFetcherService;

import java.time.LocalDate;
import java.time.ZoneId;


@Component
public class DataInitializer implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);
    private final RatesFetcherService ratesFetcherService;

    @Value("${cbr.scheduler.zone:Europe/Moscow}")
    private String zoneIdStr;

    public DataInitializer(RatesFetcherService ratesFetcherService) {
        this.ratesFetcherService = ratesFetcherService;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("Starting initial data fetch from CBR on application startup...");
        try {
            ratesFetcherService.fetchAndSaveCurrencies();
            LocalDate today = LocalDate.now(ZoneId.of(zoneIdStr));
            ratesFetcherService.fetchAndSaveDailyRates(today);
            log.info("Initial data fetch completed successfully. Database is ready.");
        } catch (Exception e) {
            log.error("Failed to fetch initial data from CBR. Application will start, but DB might be empty.", e);
        }
    }
}

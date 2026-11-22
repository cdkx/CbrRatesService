package ru.eremin.springbootprometheusgrafana.scheduler;

import io.micrometer.core.annotation.Timed;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.eremin.springbootprometheusgrafana.service.RatesFetcherService;

import java.time.LocalDate;
import java.time.ZoneId;


@Component
public class CbrScheduler {
    private static final Logger log = LoggerFactory.getLogger(CbrScheduler.class);
    private final RatesFetcherService ratesFetcherService;

    @Value("${cbr.scheduler.zone:Europe/Moscow}")
    private String zoneIdStr;

    public CbrScheduler(RatesFetcherService ratesFetcherService) {
        this.ratesFetcherService = ratesFetcherService;
    }

    @Timed("schedulerCbr")
    @Scheduled(cron = "${cbr.scheduler.cron}", zone = "${cbr.scheduler.zone}")
    public void fetchDailyRates() {
        log.info("Starting scheduled CBR rates fetch");
        try {
            LocalDate today = LocalDate.now(ZoneId.of(zoneIdStr));
            ratesFetcherService.fetchAndSaveDailyRates(today);
            log.info("Finished scheduled CBR rates fetch successfully");
        } catch (Exception e) {
            log.error("Error fetching CBR rates", e);
        }
    }
}

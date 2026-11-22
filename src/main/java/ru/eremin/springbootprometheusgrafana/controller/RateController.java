package ru.eremin.springbootprometheusgrafana.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.eremin.springbootprometheusgrafana.model.dto.RateDto;
import ru.eremin.springbootprometheusgrafana.service.RatesService;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/v1/rates")
public class RateController {
    private final RatesService ratesService;

    public RateController(RatesService ratesService) {
        this.ratesService = ratesService;
    }

    @GetMapping
    public ResponseEntity<List<RateDto>> getRates(
            @RequestParam String charCode,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo) {

        if (dateFrom == null) dateFrom = dateTo;
        return ResponseEntity.ok(ratesService.getRates(charCode, dateFrom, dateTo));
    }
}

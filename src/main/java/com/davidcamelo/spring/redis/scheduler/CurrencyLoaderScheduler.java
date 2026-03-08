package com.davidcamelo.spring.redis.scheduler;

import com.davidcamelo.spring.redis.http.client.CurrencyClient;
import com.davidcamelo.spring.redis.mapper.CurrencyMapper;
import com.davidcamelo.spring.redis.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CurrencyLoaderScheduler {
    private final CurrencyClient currencyClient;
    private final CurrencyMapper currencyMapper;
    private final CurrencyService currencyService;

    @Scheduled(cron = "*/30 * * * * *")
    public void loadCurrencies() {
        log.info("Loading currencies");
        loadAndStoreCurrencies();
        log.info("Currencies loaded");
    }

    private void loadAndStoreCurrencies() {
        currencyService.upsertAll(currencyClient.getCurrencies().response().currencies().stream().map(currencyMapper::map).toList());
    }
}

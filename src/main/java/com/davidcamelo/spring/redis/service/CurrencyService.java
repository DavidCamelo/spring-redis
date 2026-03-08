package com.davidcamelo.spring.redis.service;

import com.davidcamelo.spring.redis.cache.entity.Currency;
import com.davidcamelo.spring.redis.cache.repository.CurrencyRedisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyService {
    private final CurrencyRedisRepository currencyRedisRepository;

    public Currency getById(String code) {
        log.info("Getting currency by code: {}", code);
        return currencyRedisRepository.getById(code).orElseThrow(() -> new RuntimeException(code));
    }

    public List<Currency> getAll() {
        log.info("Getting all currencies");
        return currencyRedisRepository.getAll();
    }

    public void upsert(Currency currency) {
        log.info("Upserting currency: {}", currency.getCode());
        currencyRedisRepository.upsert(currency);
    }


    public void upsertAll(List<Currency> currencies) {
        log.info("Upserting {} currencies", currencies.size());
        currencyRedisRepository.upsertAll(currencies);
    }

    public void delete(String code) {
        log.info("Deleting currency: {}", code);
        currencyRedisRepository.delete(code);
    }

    public void deleteAll() {
        log.info("Deleting all currencies");
        currencyRedisRepository.deleteAll();
    }
}

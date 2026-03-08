package com.davidcamelo.spring.redis.cache.repository;

import com.davidcamelo.spring.redis.cache.entity.Currency;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
@RequiredArgsConstructor
public class CurrencyRedisRepository {
    public static final String CACHE_CURRENCIES = "currencies";
    private final CurrencyQueryRedisRepository currencyQueryRedisRepository;

    @Cacheable(value = CACHE_CURRENCIES, key = "#code")
    public Optional<Currency> getById(String code) {
        return currencyQueryRedisRepository.findById(code);
    }

    @Cacheable(value = CACHE_CURRENCIES)
    public List<Currency> getAll() {
        return StreamSupport.stream(currencyQueryRedisRepository.findAll().spliterator(), false).toList();
    }

    @CacheEvict(value = CACHE_CURRENCIES, key = "#currency.code")
    public void upsert(Currency currency) {
        currencyQueryRedisRepository.save(currency);
    }

    @CacheEvict(value = CACHE_CURRENCIES, allEntries = true)
    public void upsertAll(List<Currency> currencies) {
        currencyQueryRedisRepository.saveAll(currencies);
    }

    @CacheEvict(value = CACHE_CURRENCIES, key = "#code")
    public void delete(String code) {
        currencyQueryRedisRepository.deleteById(code);
    }

    @CacheEvict(value = CACHE_CURRENCIES, allEntries = true)
    public void deleteAll() {
        currencyQueryRedisRepository.deleteAll();
    }
}

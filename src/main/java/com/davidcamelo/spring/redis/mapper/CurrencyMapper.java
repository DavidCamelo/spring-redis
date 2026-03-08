package com.davidcamelo.spring.redis.mapper;

import com.davidcamelo.spring.redis.cache.entity.Currency;
import com.davidcamelo.spring.redis.dto.CurrencyDTO;
import org.springframework.stereotype.Component;

@Component
public class CurrencyMapper {

    public CurrencyDTO map(Currency currency) {
        return CurrencyDTO.builder()
                .code(currency.getCode())
                .symbol(currency.getSymbol())
                .name(currency.getName())
                .ratePerUsd(currency.getRatePerUsd())
                .lastModified(currency.getLastModified())
                .build();
    }

    public Currency map(CurrencyDTO dto) {
        var currency = new Currency();
        currency.setCode(dto.code());
        currency.setName(dto.name());
        currency.setSymbol(dto.symbol());
        currency.setRatePerUsd(dto.ratePerUsd());
        currency.setLastModified(dto.lastModified());
        return currency;
    }
}

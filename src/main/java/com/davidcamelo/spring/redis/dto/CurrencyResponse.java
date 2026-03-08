package com.davidcamelo.spring.redis.dto;

import java.util.List;

public record CurrencyResponse(
        String status,
        List<CurrencyDTO> currencies
) { }

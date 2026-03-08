package com.davidcamelo.spring.redis.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CurrencyDTO (
        String code,
        String symbol,
        String name,
        @JsonProperty("rate_per_usd")
        Double ratePerUsd,
        @JsonProperty("last_modified")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime lastModified
) { }

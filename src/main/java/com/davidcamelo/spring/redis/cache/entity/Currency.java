package com.davidcamelo.spring.redis.cache.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.time.LocalDateTime;

@RedisHash("currency")
@Data
public class Currency implements Serializable {
    @Id
    private String code;
    private String symbol;
    private String name;
    private Double ratePerUsd;
    private LocalDateTime lastModified;
}

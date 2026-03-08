package com.davidcamelo.spring.redis.cache.repository;

import com.davidcamelo.spring.redis.cache.entity.Currency;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CurrencyQueryRedisRepository extends CrudRepository<Currency, String> {
}

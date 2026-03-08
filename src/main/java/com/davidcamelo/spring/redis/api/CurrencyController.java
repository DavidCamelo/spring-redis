package com.davidcamelo.spring.redis.api;

import com.davidcamelo.spring.redis.service.CurrencyService;
import com.davidcamelo.spring.redis.mapper.CurrencyMapper;
import com.davidcamelo.spring.redis.dto.CurrencyDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/currency")
@RequiredArgsConstructor
public class CurrencyController {
    private final CurrencyService service;
    private final CurrencyMapper currencyMapper;

    @GetMapping
    public ResponseEntity<List<CurrencyDTO>> getCurrencies() {
        return ResponseEntity.ok(service.getAll().stream().map(currencyMapper::map).toList());
    }

    @GetMapping("{code}")
    public ResponseEntity<CurrencyDTO> getCurrency(@PathVariable String code) {
        return ResponseEntity.ok(currencyMapper.map(service.getById(code)));
    }
}

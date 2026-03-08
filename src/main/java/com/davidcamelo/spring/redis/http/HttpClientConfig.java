package com.davidcamelo.spring.redis.http;

import com.davidcamelo.spring.redis.http.client.CurrencyClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(CurrencyClient.class)
public class HttpClientConfig {
}

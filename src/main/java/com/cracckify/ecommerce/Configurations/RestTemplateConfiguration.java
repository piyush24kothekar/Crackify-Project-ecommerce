package com.cracckify.ecommerce.Configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestTemplateConfiguration {

    @Bean
    public RestClient  getRestClientConfiguration()
    {
        return RestClient.builder()
                .baseUrl("https://fakestoreapi.com")
                .build();
    }
}

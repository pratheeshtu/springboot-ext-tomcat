package com.example.demo.config;

import com.example.demo.pojo.Address;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ApplicationConfig {
    @Bean
    public RestTemplate getRestTemplate() {
        return new RestTemplate();
    }

    @Bean
    public Address getAddress() {
        Address address = new Address();
        address.setHouse("123");
        address.setStreet("Main St");
        address.setCity("Springfield");
        address.setState("IL");
        address.setZip("62701");
        return address;
    }
}

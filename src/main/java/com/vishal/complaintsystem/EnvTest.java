package com.vishal.complaintsystem;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class EnvTest {

    @Value("${DATASOURCE_URL:NOT_FOUND}")
    private String envUrl;

    @Value("${spring.datasource.url:NOT_FOUND}")
    private String springUrl;

    @PostConstruct
    public void test() {
        System.out.println("ENV URL = " + envUrl);
        System.out.println("SPRING URL = " + springUrl);
    }
}
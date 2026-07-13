package com.example.cameladvicewithendpointdsl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CamelAdvicewithEndpointdslApplication {

    public static void main(String[] args) {
        SpringApplication.run(CamelAdvicewithEndpointdslApplication.class, args);
    }

}

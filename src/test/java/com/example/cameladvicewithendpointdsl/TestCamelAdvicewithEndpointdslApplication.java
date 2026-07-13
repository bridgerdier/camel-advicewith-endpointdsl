package com.example.cameladvicewithendpointdsl;

import org.springframework.boot.SpringApplication;

public class TestCamelAdvicewithEndpointdslApplication {

	public static void main(String[] args) {
		SpringApplication.from(CamelAdvicewithEndpointdslApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

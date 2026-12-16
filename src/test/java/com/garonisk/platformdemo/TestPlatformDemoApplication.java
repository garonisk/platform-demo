package com.garonisk.platformdemo;

import org.springframework.boot.SpringApplication;

public class TestPlatformDemoApplication {

	public static void main(String[] args) {
		SpringApplication.from(PlatformDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

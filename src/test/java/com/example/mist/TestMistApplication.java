package com.example.mist;

import org.springframework.boot.SpringApplication;

public class TestMistApplication {

	public static void main(String[] args) {
		SpringApplication.from(MistApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

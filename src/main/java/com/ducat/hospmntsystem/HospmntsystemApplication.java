package com.ducat.hospmntsystem;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class HospmntsystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospmntsystemApplication.class, args);
        log.info("server is run.");
	}

}

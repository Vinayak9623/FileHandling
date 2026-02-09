package com.file;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FileHandlingApplication {

    private static final Logger log = LoggerFactory.getLogger(FileHandlingApplication.class);

    public static void main(String[] args) {
		SpringApplication.run(FileHandlingApplication.class, args);
        log.info("Welcome to File Handling");
	}

}

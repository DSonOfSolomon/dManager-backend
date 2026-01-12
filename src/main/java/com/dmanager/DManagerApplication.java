package com.dmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DManagerApplication.class, args);
	}
	@GetMapping("/dManager")
	public String dManager(){

        return "Welcome to dManager 🤝";
    }

}

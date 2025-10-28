package com.Test.freelancer_api_fetcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.Controller", "com.Service", "com.Model"})
public class FreelancerApiFetcherApplication {

	public static void main(String[] args) {
		SpringApplication.run(FreelancerApiFetcherApplication.class, args);
	}

}

package com.server.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.microsoft.applicationinsights.attach.ApplicationInsights;

@SpringBootApplication
//@EnableEurekaServer
public class DiscoveryServerApplication {

	public static void main(String[] args) {
		ApplicationInsights.attach();
		SpringApplication.run(DiscoveryServerApplication.class, args);
	}

}

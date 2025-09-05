package com.ses.server.ses_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class SesServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SesServerApplication.class, args);
		System.out.println("Server Running");
	}

}

package com.ajay;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.ajay",
        "com.ajayRunner"
})
public class SpringRestWebClientConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRestWebClientConsumerApplication.class, args);
	}

}

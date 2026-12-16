package com.ajayRunner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
@Component
public class UserWebclientconsumerRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub

		
		   System.out.println("Consumer Started");

	        WebClient client = WebClient.create();

	        try {
	            String response = client.get()
	                    .uri("http://localhost:8081/user")
	                    .retrieve()
	                    .bodyToMono(String.class)
	                    .block();

	            System.out.println("Provider Response: " + response);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        System.out.println("Consumer Completed");
	}

}

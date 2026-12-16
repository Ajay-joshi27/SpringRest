package com.ajay.Runner;

import java.io.IOException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.service.registry.ImportHttpServices.Container;

@Component
public class UserRunner implements CommandLineRunner
{
static {
	System.out.println("UserRunner.enclosing_method()");
}
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		RestTemplate temp = new RestTemplate();
		
		 String URL1 = "http://localhost:9999/user/2";
		
		ResponseEntity<String> entity = temp.getForEntity(URL1, String.class);
		System.out.println(entity);
	}

	

}

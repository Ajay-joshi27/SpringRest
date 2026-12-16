package com.ajay.Runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ajay.Entity.User;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.ObjectReader;

@Component
public class UserRunnner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		ObjectMapper mapper = new ObjectMapper();
		ObjectReader u = mapper.readerFor(User.class);
		System.out.println(u.toString());

		String s = mapper.writeValueAsString(new User(1, "ajay joshi", 23));
		System.out.println(s);
		
	}

}

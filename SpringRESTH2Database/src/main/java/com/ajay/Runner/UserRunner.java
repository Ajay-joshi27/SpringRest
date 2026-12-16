package com.ajay.Runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ajay.Entity.UserTable;
import com.ajay.Service.UserService;

@Component
public class UserRunner implements CommandLineRunner {
	
	@Autowired
	private UserService service;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		UserTable  u = new UserTable();
		u.setMarried(true);
		u.setName("ajay");
		
		System.out.println(service.save(u));
		
	}

}

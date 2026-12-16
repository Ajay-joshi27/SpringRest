package com.ajay.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ajay.Entity.UserTable;
import com.ajay.Repository.Userrepo;


@Service
public class UserService {

	@Autowired
	private Userrepo repo;
	
	
	public String save(UserTable user) {
		repo.save(user);
		System.out.println(repo.findAll()); 
		return "user data saved";
	}
	
}

package com.ajay.Controller;


import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ajay.ExceptionHandling.IdNotFound;

@RestController
public class UserController {

	@PostMapping(value="/user/{id}")
	public ResponseEntity<?> getid(@PathVariable Integer id){
		HttpHeaders header = new HttpHeaders();
		ResponseEntity<?> resp = null;
		
		if(id==5) {
			header.add("id", "found");
			resp = new ResponseEntity<String>("id found",header,HttpStatus.OK);
		}else {
			throw new IdNotFound("Please enter correct Id");
		}
		return resp;
		}
	}

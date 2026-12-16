package com.ajay.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

	@GetMapping(value = "/user/{id}")
	public ResponseEntity<?> getidDetails(@PathVariable String id) {
		return new ResponseEntity<String>("hlo ajay joshi ur id is == " + id + " ", HttpStatus.OK);
	}

}

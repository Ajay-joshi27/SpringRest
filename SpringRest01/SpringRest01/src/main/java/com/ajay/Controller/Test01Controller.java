package com.ajay.Controller;

import java.net.http.HttpRequest;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test01Controller {

	@GetMapping("/hlo")
	public ResponseEntity<String> find(){
		String body="hlo";
		return new ResponseEntity<String>(body,HttpStatus.OK);
	}
	
	@PostMapping("/a")
	public ResponseEntity<?> finda(@RequestHeader Map<String,String> header){
		
		return new ResponseEntity<Map<String,String>>(header,HttpStatus.OK);
	}
	

}

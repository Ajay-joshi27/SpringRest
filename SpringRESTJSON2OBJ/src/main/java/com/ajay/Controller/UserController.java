package com.ajay.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ajay.Entity.User;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import tools.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;


@RestController
public class UserController {
	@Operation(summary = "Get user from provider")
	@ApiResponses(value = {
	    @ApiResponse(
	        responseCode = "200",
	        description = "Found the user",
	        content = @Content(
	            mediaType = "application/json",
	            schema = @Schema(implementation = User.class)
	        )
	    ),
	    @ApiResponse(
	    		responseCode = "404", description = "enter correct data",
	    		content = @Content(mediaType = "application/json" ,
	    		schema =@Schema(implementation = User.class))
	    		)
	})


	@PostMapping(value = "/getuser")
	public ResponseEntity<?> getuser(@RequestBody @Valid String user) {
//		String body=user.toString();
		ObjectMapper mapper = new ObjectMapper();
		User json = mapper.readValue(user, User.class);
		return new ResponseEntity<User>(json, HttpStatus.OK);
	}

	@GetMapping(value = "/gd")
	public ResponseEntity<?> getuserr() {
//		
		return new ResponseEntity<String>("hlo", HttpStatus.OK);
	}

}

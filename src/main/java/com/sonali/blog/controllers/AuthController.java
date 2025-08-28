package com.sonali.blog.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sonali.blog.exceptions.ApiException;
import com.sonali.blog.payloads.ApiResponse;
import com.sonali.blog.payloads.JwtAuthRequest;
import com.sonali.blog.payloads.JwtAuthResponse;
import com.sonali.blog.payloads.UserDto;
import com.sonali.blog.security.JwtTokenHelper;
import com.sonali.blog.services.UserService;

@RestController
@RequestMapping("/api/v1/auth/")
public class AuthController {
	
	@Autowired
	private JwtTokenHelper jwtTokenHelper;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/login")
	public ResponseEntity<?> createToken(@RequestBody JwtAuthRequest request) {
	    try {
	        this.authenticate(request.getUsername(), request.getPassword());

	        UserDetails userDetails = this.userDetailsService.loadUserByUsername(request.getUsername());
	        String token = this.jwtTokenHelper.generateToken(userDetails);

	        JwtAuthResponse response = new JwtAuthResponse();
	        response.setToken(token);
	        response.setUsername(userDetails.getUsername());

	        return new ResponseEntity<>(response, HttpStatus.OK);
	    } catch (BadCredentialsException e) {
	        return new ResponseEntity<>("Invalid username or password", HttpStatus.UNAUTHORIZED);
	    }
	}



	private void authenticate(String username, String password) {
	    try {
	        UsernamePasswordAuthenticationToken authToken =
	                new UsernamePasswordAuthenticationToken(username, password);
	        authenticationManager.authenticate(authToken);
	    } catch (BadCredentialsException e) {
	    	throw new ApiException("Invalid username or password !!");  // rethrow same exception, don’t wrap in RuntimeException
	    }
	}
	
	//register new api
	@PostMapping("/register")
	public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto){
		
	 UserDto registeredUser = 	this.userService.registerNewUser(userDto);
	 
	 return new ResponseEntity<UserDto>(registeredUser, HttpStatus.CREATED);
				
	}
	
	@ExceptionHandler(ApiException.class)
	public ResponseEntity<ApiResponse> handleApiException(ApiException ex) {
		String message = ex.getMessage();
		ApiResponse apiResponse = new ApiResponse(message, true);
		return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.BAD_REQUEST);
	}
		
		
	}



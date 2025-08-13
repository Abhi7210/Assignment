package com.abhishek.main.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhishek.main.model.Response;
import com.abhishek.main.service.LoanService;

@RestController
@RequestMapping("/api/v1")
public class LoanController {
	
	private static final Logger logger = LoggerFactory.getLogger(LoanController.class);
	
	@Autowired
	LoanService service;
	
	@GetMapping("/get")
	public Response fetched(@RequestParam String id) {
		
		Response response = service.fetched(id);
		logger.info("Successfully fetched and Stored for {} id",id);
		
		return response;
		
	}

}

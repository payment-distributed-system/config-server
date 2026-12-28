package com.hulkhiretech.payments.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddController {

	private Logger logger = LoggerFactory.getLogger(AddController.class);

	@GetMapping("/add")
	public int add1(@RequestParam int num1, @RequestParam int num2) {
		logger.info("num1:{}|num2:{}", num1, num2);

		int sumResult = num1 + num2;
		logger.info("sumResult:{}", sumResult);

		return sumResult;
	}
}


package com.basic.demo_spbootapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //this class will be registered as controller  which takes registers
@RequestMapping("/api/demo")
public class DemoController {
	
	@GetMapping
	public String getData()
	{
		return "Hello Good Morining";
	}

}

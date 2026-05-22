package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class myController {
	
	
	@GetMapping("/")
	public String getIndex() {
		
		
		return "index";
		
	}
	
	@GetMapping("/gestore") 
		public String getGestore() {
		
		return "gestore";
	}

	@GetMapping("/store")
	    public String getStore() {
		
		return "store";
	}
}

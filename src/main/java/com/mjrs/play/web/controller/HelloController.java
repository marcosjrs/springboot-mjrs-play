package com.mjrs.play.web.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mjrs.play.domain.service.MjrsPlayAiService;

@RestController
public class HelloController {
    private final MjrsPlayAiService aiService;
    private final String name;
    

    public HelloController(@Value("${spring.application.name}") String AppName, MjrsPlayAiService aiService) {
        this.name = AppName;
        this.aiService = aiService;
    }

	@GetMapping("/hello")
	public String hello() {
        // return "Hello World!";
		return aiService.generateGretting(name);
	}
}

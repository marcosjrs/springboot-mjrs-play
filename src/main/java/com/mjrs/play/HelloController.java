package com.mjrs.play;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final MjrsPlayAiService aiService;
    private final String name;
    

    public HelloController(@Value("${spring.application.name}") String AppName, MjrsPlayAiService aiService) {
        this.name = AppName;
        this.aiService = aiService;
    }

	@GetMapping("/")
	public String hello() {
        // return "Hello World!";
		return aiService.generateGretting(name);
	}
}

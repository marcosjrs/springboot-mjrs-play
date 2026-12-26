package com.mjrs.play;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final MjrsPlayAiService aiService;

    public HelloController(MjrsPlayAiService aiService) {
        this.aiService = aiService;
    }

	@GetMapping("/")
	public String hello() {
        // return "Hello World!";
		return aiService.generateGretting();
	}
}

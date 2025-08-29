package com.esther.learn.spring_ai_basics.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlayerController{
	
	private final ChatClient chatClient;
	
	public PlayerController(ChatClient.Builder chatClient) {
		this.chatClient = chatClient.build();
	}
	
	
	@GetMapping("/players")
	String getPlayers(@RequestParam String sports) {
		
		String message = "Get the acheivements of 5 players from the sports {sports}";
		
		PromptTemplate template = new PromptTemplate(message);
		
		Prompt prompt = template.create(Map.of("sports",sports));
		
		ChatResponse response = chatClient.prompt(prompt)
				.call()
				.chatResponse();
		
		return response.getResult()
				.getOutput()
				.getText();
		
	}
}
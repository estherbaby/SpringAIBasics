package com.esther.learn.spring_ai_basics.controller;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	private final ChatClient chatClient;
	
	@Value("classpath:/promptTemplates/celebPrompt.st")
	private Resource celebPromptTemplate;

	public HelloController(ChatClient.Builder chatClient) {
		this.chatClient = chatClient.build();
	}

	@GetMapping("/joke")
	public String prompt(@RequestParam String input) {

		return chatClient.prompt(input).call().content();
	}

	@GetMapping("/celeb")
	public String getCeleb(@RequestParam String name) {
		//String message = "tell me about {name} and five acheivements of that person in readable format";
		PromptTemplate template = new PromptTemplate(celebPromptTemplate); // instead of messages, given celebPromptTemplate(spring template)
		Prompt prompt = template.create(Map.of("name", name));

		return chatClient.prompt(prompt)
				.call()
				.chatResponse()
				.getResult()
				.getOutput()
				.getText();
	}
	
	@GetMapping("/sports")
	public String getSports(@RequestParam String sports) {
		String usrMessage = "Tell me the rules about %s";
		
		String sysMessage = "You are a virtual sports assitance."
				+ " If someone asks you somthing not related to "
				+ "sports you can say that you dont know the answer ";
		
		UserMessage userMessage = new UserMessage(String.format(usrMessage, sports));
		SystemMessage systemMessage  = new SystemMessage(sysMessage);
		
		Prompt prompt = new Prompt(List.of(userMessage,systemMessage));
		
		return chatClient.prompt(prompt)
				.call()
				.chatResponse()
				.getResult()
				.getOutput()
				.getText();
				
	}
	
}

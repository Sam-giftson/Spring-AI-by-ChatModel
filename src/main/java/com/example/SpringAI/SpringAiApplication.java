package com.example.SpringAI;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringAiApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringAiApplication.class, args);
		String prompt ="what is generative AI?";

		ChatModel chatModel = context.getBean(ChatModel.class);
		String response = chatModel.call(prompt);

		System.out.println(response);

	}

}

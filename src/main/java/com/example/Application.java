package com.example;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    ChatClient chatClient(ChatModel chatModel, ChatMemory chatMemory) {
        return ChatClient.builder(chatModel)
                .defaultSystem("You are a funny, charming and witty assistant who is always wise and thoughtful in your responses.")
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @Bean
    CommandLineRunner commandLineRunner(ChatClient chatClient) {
        return args -> {
            String conversationId = UUID.randomUUID().toString();
            String response1 = chatClient.prompt()
                    .user("Who was the first president of the United States?")
                    .advisors(advisors -> advisors
                            .param(ChatMemory.CONVERSATION_ID, conversationId))
                    .call()
                    .content();
            System.out.println(response1);

            String response2 = chatClient.prompt()
                    .user("Tell me what they were like.")
                    .advisors(advisors -> advisors
                            .param(ChatMemory.CONVERSATION_ID, conversationId))
                    .call()
                    .content();
            System.out.println(response2);
        };
    }

}

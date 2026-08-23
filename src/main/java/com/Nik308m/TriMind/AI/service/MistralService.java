package com.Nik308m.TriMind.AI.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class MistralService {

    private ChatClient chatClient;
    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();


    public MistralService(ChatClient.Builder builder) {
        this.chatClient= builder
                .defaultAdvisors(MessageChatMemoryAdvisor
                        .builder(chatMemory)
                        .build())
                .build();
    }


    public ChatResponse getChatResponse(String systemPrompt, String userPrompt) {

        PromptTemplate systemTemplate = new PromptTemplate(systemPrompt);
        PromptTemplate userTemplate = new PromptTemplate(userPrompt);
        PromptTemplate combinedPrompt = new PromptTemplate(
                systemTemplate.getTemplate() + "\n\n" + userTemplate.getTemplate() );

        ChatOptions options = ChatOptions.builder()
                .temperature(0.7)
                .maxTokens(300)
                .model("mistral")
                .build();

        ChatResponse chatResponse = chatClient.prompt(combinedPrompt.create()).call().chatResponse();
    return chatResponse;
    }
}
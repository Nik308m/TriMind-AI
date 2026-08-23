/*package com.Nik308m.TriMind.AI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NIKGPT_Controller {

    private final ChatClient chatClient;
    ChatMemory chatMemory = MessageWindowChatMemory.builder().build();
    private final Prompt prompt;

    public NIKGPT_Controller(ChatClient.Builder builder,  ) {
        this.chatClient= builder
                .defaultAdvisors(MessageChatMemoryAdvisor
                .builder(chatMemory)
                .build())
                .build();
    }

    @GetMapping("/API/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        ChatResponse chatResponse= chatClient.prompt(message)
                .call()
                .chatResponse();

        String modelInfo = chatResponse.getMetadata().getModel();
        System.out.println("Model used is "+modelInfo);

        String response = chatResponse.getResult()
                .getOutput()
                .getText();
        return ResponseEntity.ok(response);
    }


}
*/
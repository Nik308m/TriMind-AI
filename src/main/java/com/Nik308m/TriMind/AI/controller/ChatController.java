package com.Nik308m.TriMind.AI.controller;


import com.Nik308m.TriMind.AI.service.MistralService;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ChatController {

    @Autowired
    private MistralService mistralService;

    @PostMapping("/nik-gpt")
    public ResponseEntity<String> nikGpt(@RequestBody Map<String, String> body) {
        String userMessage = body.get("message");

        String systemPrompt = "You are Nik GPT (similar to Chat GPT or Claude AI), a smart, friendly enterprise AI assistant. " +
                "Answer clearly, professionally, and concisely like ChatGPT.";


        ChatResponse chatResponse =  mistralService.getChatResponse(systemPrompt, userMessage);

        String text = chatResponse.getResults()
                .get(0)
                .getOutput().getText();
       return  new ResponseEntity<>(text, HttpStatus.OK);
    }

    @PostMapping("/email-assistant")
    public ResponseEntity<String> emailAssistant(@RequestBody Map<String, String> body) {
        String userMessage = body.get("message");

        String systemPrompt = "You are an Email Assistant. Write professional, well-structured emails. " +
                "Always format output properly with subject, greeting, body, and closing.";

        ChatResponse chatResponse =  mistralService.getChatResponse(systemPrompt, userMessage);

        String text = chatResponse.getResults()
                .get(0)
                .getOutput().getText();
        return  new ResponseEntity<>(text, HttpStatus.OK);
    }

    @PostMapping("/code-assistant")
    public ResponseEntity<String> codeAssistant(@RequestBody Map<String, String> body) {
        String userMessage = body.get("message");

        String systemPrompt = """ 
                You are a Code Assistant (Help coding for Java,\s
                C++, JavaScrpt, Python, HTML, CSS, SQL etc programming Languages. Provide clean,\s
                correct, and well-explained code.\s
                                Use proper formatting and include comments.

""";

        ChatResponse chatResponse =  mistralService.getChatResponse(systemPrompt, userMessage);

        String text = chatResponse.getResults()
                .get(0)
                .getOutput().getText();
        return  new ResponseEntity<>(text, HttpStatus.OK);
    }
}

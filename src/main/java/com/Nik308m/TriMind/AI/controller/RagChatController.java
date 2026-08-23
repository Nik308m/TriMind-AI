/*package com.Nik308m.TriMind.AI.controller;


//import com.Nik308m.TriMind.AI.service.RagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class RagChatController {

    @Autowired
    private RagService ragService;

    @PostMapping("/nik-gpt")
    public Map<String, Object> nikGpt(@RequestBody Map<String, String> body) {

        String userMessage = body.get("message");

        String systemPrompt = "You are Nik GPT, a smart enterprise assistant. " +
                "Answer clearly with context awareness.";

        return ragService.processWithRag("nik", systemPrompt, userMessage);
    }

    @PostMapping("/email-assistant")
    public Map<String, Object> emailAssistant(@RequestBody Map<String, String> body) {

        String userMessage = body.get("message");

        String systemPrompt = "You are an email assistant. Generate structured professional emails.";

        return ragService.processWithRag("email", systemPrompt, userMessage);
    }

    @PostMapping("/code-assistant")
    public Map<String, Object> codeAssistant(@RequestBody Map<String, String> body) {

        String userMessage = body.get("message");

        String systemPrompt = "You are a coding expert. Provide clean, optimized, well-explained code.";

        return ragService.processWithRag("code", systemPrompt, userMessage);
    }
}*/
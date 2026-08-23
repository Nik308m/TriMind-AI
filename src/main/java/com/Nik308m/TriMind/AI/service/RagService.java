/*package com.Nik308m.TriMind.AI.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RagService {

    @Autowired
    private VectorStoreService vectorStoreService;

    @Autowired
    private MemoryService memoryService;

    @Autowired
    private MistralService mistralService;

    public Map<String, Object> processWithRag(String assistantType,
                                              String systemPrompt,
                                              String userMessage) {

        // 1. Get recent chat memory
        List<Map<String, String>> history =
                memoryService.getRecentMessages(assistantType);

        // 2. Retrieve relevant context from vector DB
        List<String> relevantDocs =
                vectorStoreService.searchSimilar(userMessage, assistantType);

        String context = String.join("\n", relevantDocs);

        // 3. Build final messages
        List<Map<String, String>> messages = new ArrayList<>();

        messages.add(Map.of(
                "role", "system",
                "content", systemPrompt +
                        "\nUse the following context if relevant:\n" + context
        ));

        messages.addAll(history);

        messages.add(Map.of(
                "role", "user",
                "content", userMessage
        ));

        // 4. Call Mistral
        String reply = mistralService.call(messages);

        // 5. Save memory
        memoryService.saveMessage(assistantType, "user", userMessage);
        memoryService.saveMessage(assistantType, "assistant", reply);

        // 6. Store embeddings for future retrieval
        vectorStoreService.store(userMessage, assistantType);
        vectorStoreService.store(reply, assistantType);

        return Map.of(
                "role", "assistant",
                "reply", reply
        );
  }
}

 */
package net.zoungrana.chatbotservice.api;

import net.zoungrana.chatbotservice.ai.BankingAssistant;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/chatbot")
public class ChatbotController {
    private final BankingAssistant assistant;

    public ChatbotController(BankingAssistant assistant) {
        this.assistant = assistant;
    }

    @PostMapping("/messages")
    public ChatResponse sendMessage(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le message est obligatoire.");
        }

        String conversationId = request.conversationId() == null || request.conversationId().isBlank()
                ? UUID.randomUUID().toString()
                : request.conversationId().trim();
        String answer = assistant.answer("http:" + conversationId, request.message().trim());
        return new ChatResponse(conversationId, answer);
    }

    public record ChatRequest(String conversationId, String message) {
    }

    public record ChatResponse(String conversationId, String answer) {
    }
}

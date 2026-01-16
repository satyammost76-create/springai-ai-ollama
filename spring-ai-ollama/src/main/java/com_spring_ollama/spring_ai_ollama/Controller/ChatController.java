
package com_spring_ollama.spring_ai_ollama.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class   ChatController {

    private final ChatClient chatClient;

    // ✅ Constructor injection
    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    // ✅ Pass prompt to LLM
    @GetMapping("/chat")
    public ResponseEntity<String> chat(
            @RequestParam(value = "q") String message) {

        String responseContent =
                chatClient.prompt(message)
                        .call()
                        .content();

        return ResponseEntity.ok(responseContent);
    }
}

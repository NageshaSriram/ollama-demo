package com.ollama.demo;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
record ChatApi(ChatClient ai) {

    @PostMapping("/ask")
    String ask(@RequestBody String question) {

        return ai.prompt()
                .user(question)
                .call()
                .content();
    }
}


package org.example.controller;

import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.chat.ChatRequest;
import org.example.service.AiChatService;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/chat")
public class ChatController {

    private final AiChatService aiChatService;

    @PermitAll
    @PostMapping
    public String ask(@RequestBody @Valid ChatRequest question) {
        return aiChatService.ask(question);
    }

}

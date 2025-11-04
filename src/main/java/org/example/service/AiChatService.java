package org.example.service;

import org.example.dto.chat.ChatRequest;

public interface AiChatService {


//    String processQuestion(ChatRequest question);

    String ask(ChatRequest question);
}

package org.example.dto.chat;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatRequest {
    @Column(columnDefinition = "text")
    private String question;
}

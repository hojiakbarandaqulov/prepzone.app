package org.example.service;

import lombok.AllArgsConstructor;
import org.example.enums.EmailType;
import org.example.model.EmailHistory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

public interface EmailHistoryService {

     void create(String email, String code, EmailType emailType);

     Long getEmailCount(String email);

     void check(String email, String code);
}

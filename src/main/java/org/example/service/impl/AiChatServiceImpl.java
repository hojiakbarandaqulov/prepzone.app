package org.example.service.impl;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.chat.ChatRequest;
import org.example.service.AiChatService;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@Service
public class AiChatServiceImpl implements AiChatService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public String ask(ChatRequest message) {
        JSONObject content = new JSONObject(Map.of(
                "contents", List.of(Map.of(
                        "parts", List.of(Map.of("text", message.getQuestion()))
                ))
        ));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        String geminiApiKey = "AIzaSyD3M2dJy_cbJhIms5LFRAqc3I9-Ku_Szao";
        HttpEntity<String> entity = new HttpEntity<>(content.toString(), headers);
        String geminiApiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";
        ResponseEntity<String> response = restTemplate.exchange(
                geminiApiUrl + "?key=" + geminiApiKey,
                HttpMethod.POST,
                entity,
                String.class
        );

        JSONObject resJson = new JSONObject(response.getBody());
        JSONArray parts = resJson
                .getJSONArray("candidates")
                .getJSONObject(0)
                .getJSONObject("content")
                .getJSONArray("parts");

        return parts.getJSONObject(0).getString("text");
    }

  /*  public String processQuestion(ChatRequest question){
       String classificationPrompt = """
                Savolni quyidagi kategoriyalardan biriga ajrat:
                - PROGRAMMING (IT, coding, Java, Spring, SQL, HTML, JS)
                - FAN (Matematika, Fizika, Kimyo, Tarix, Geometriya, DTM fanlar)
                - OTHER (agar aloqasi bo‘lmasa)

                Faqat kategoriya nomini qaytar.
                Savol: %s
                """.formatted(question.getQuestion());
       String category=openAiChatModel.call(new Prompt(classificationPrompt)).getResult().getOutput().getText();

        assert category != null;
        if (category.equals("OTHER")) {
            return "Bu savol kurs mavzulariga tegishli emas. Iltimos fan yoki dasturlash bo‘yicha savol bering.";
        }

        String answerPrompt = """
                Savolga o‘zbek tilida tushunarli qilib, o‘qituvchi uslubida javob ber.
                Savol: %s
                """.formatted(question);

        return openAiChatModel.call(new Prompt(answerPrompt))
                .getResult().getOutput().getText();
    }

    @Override
    public String ask(String message) {
        Prompt prompt = new Prompt(message);
        return this.openAiChatModel.call(prompt).getResult().getOutput().getText();
    }*/

}

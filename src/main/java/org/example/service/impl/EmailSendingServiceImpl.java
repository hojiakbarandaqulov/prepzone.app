package org.example.service.impl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.enums.EmailType;
import org.example.exp.AppBadException;
import org.example.repository.EmailHistoryRepository;
import org.example.service.EmailHistoryService;
import org.example.service.EmailSendingService;
import org.example.util.JwtUtil;
import org.example.util.RandomUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class EmailSendingServiceImpl implements EmailSendingService {

    @Value("${spring.mail.username}")
    private String fromAccount;

    @Value("${server.domain}")
    private String serverDomain;

    @Value("${server.port}")
    private String serverPort;

    private final EmailHistoryService emailHistoryService;
    private final EmailHistoryRepository emailHistoryRepository;
    private final JavaMailSender mailSender;


    @Override
    public void sendRegistrationEmail(String email, Long profileId) {
        String subject = "Complete registration";
        String body = "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "<head>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <title>Title</title>\n" +
                "    <style>\n" +
                "        .button:hover {\n" +
                "            background-color: #dd4444;\n" +
                "        }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "\n" +
                "<h1>Complete registration verification</h1>\n" +
                "<p>Please click to button for completing registration: <a style=\"padding: 10px 30px;\n" +
                "display: inline-block;\n" +
                "text-decoration: none;\n" +
                "collapse: white;\n" +
                "background-color:  indianred;\" href=\"%s:%s/auth/verification/%s\"\n" +
                "target=\"_blank\"> Click\n" +
                "    there</a></p>\n" +
                "</body>\n" +
                "</html>";
        body = String.format(body, serverDomain,serverPort, JwtUtil.encode(profileId, email));
        sendMimeEmail(email, subject, body);
    }

    // We will continue this code in the reset API
    public void sentResetPasswordEmail(String username) {
        String code = RandomUtil.getRandomCode();
        String subject = "Reset password Conformation";
        String body = "How are you. This is confirm code reset password send code: " + code;
        checkAndSendMineEmail(username, subject, body,code);
    }

    private void checkAndSendMineEmail(String email, String subject, String body, String code) {
        Long count = emailHistoryService.getEmailCount(email);
        if (count >= 3) {
            throw  new AppBadException("email reached sms");
        }

        sendMimeEmail(email, subject, body);
        emailHistoryService.create(email, code, EmailType.RESET_PASSWORD);
    }

    private void sendMimeEmail(String email, String subject, String body) {
        try {
            MimeMessage msg = mailSender.createMimeMessage();
            msg.setFrom(fromAccount);
            MimeMessageHelper helper = new MimeMessageHelper(msg, true);
            helper.setTo(email);
            helper.setSubject(subject);
            helper.setText(body, true);
            CompletableFuture.runAsync(() -> {
                mailSender.send(msg);
            });
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

}

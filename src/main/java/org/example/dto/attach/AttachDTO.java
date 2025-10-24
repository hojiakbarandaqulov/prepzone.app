package org.example.dto.attach;


import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AttachDTO {
    private String id;
    private String originalName;
    private String url;
    private String extension;
}

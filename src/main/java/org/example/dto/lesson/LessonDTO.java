package org.example.dto.lesson;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LessonDTO {
    private  Long id;
    @NotNull(message = "courseId required")
    private Long courseId;
    @NotBlank(message = "lessonName required")
    private String lessonName;
    @NotBlank(message = "lessonExplanation required")
    private String lessonExplanation;
    @NotBlank(message = "lessonHomework")
    private String lessonHomework;
    @NotBlank(message = "videoLink required")
    private String videoLink;
}

package org.example.dto.lesson;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLessonDTO {
    private Long id;
    private Long courseId;
    private String lessonName;
    private String lessonExplanation;
    private String lessonHomework;
    private String videoLink;
    private Boolean locked;
}

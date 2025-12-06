package org.example.dto.lesson;

import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.example.model.Course;

@Data
public class LessonCreateDTO {
    @NotNull(message = "courseId required")
    private Long courseId;
    @NotBlank(message = "lessonName required")
    private String lessonName;
    @NotBlank(message = "lessonExplanation required")
    private String lessonExplanation;
    @NotBlank(message = "lessonConfirmTest")
    private String lessonConfirmTest;
    @NotBlank(message = "videoLink required")
    private String videoLink;
}

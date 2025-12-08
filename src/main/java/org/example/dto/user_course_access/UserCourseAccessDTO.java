package org.example.dto.user_course_access;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.model.Course;
import org.example.model.Profile;

@Getter
@Setter
public class UserCourseAccessDTO {
    private Long userId;
    private Long courseId;
    private Integer maxBlock;
}

package org.example.dto.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseUpdateDTO {
    @NotNull(message = "id required")
    private Long id;
    @NotBlank(message = "name required")
    private String name;
    @NotBlank(message = "roadmap required")
    private String roadmap;
    @NotBlank(message = "description required")
    private String description;
    @NotNull(message = "price required")
    private Double price;
}

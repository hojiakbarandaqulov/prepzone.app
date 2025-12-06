package org.example.dto.course;

import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    private String name;
    private String roadmap;
    private String description;
    private Double price;
}

package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;

public interface CourseService {

    ApiResponse<String> create(CourseCreateDTO course);

    ApiResponse<CourseDTO> getById(Long id);
}

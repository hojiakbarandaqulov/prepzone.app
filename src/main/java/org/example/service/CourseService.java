package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreate;

public interface CourseService {

    ApiResponse<String> create(CourseCreate course);
}

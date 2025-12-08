package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;
import org.example.dto.course.CourseRoadmapDTO;
import org.example.dto.course.CourseUpdateDTO;
import org.example.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Set;

public interface CourseService {

    ApiResponse<String> create(CourseCreateDTO course);

    ApiResponse<CourseDTO> getById(Long id);

    ApiResponse<Page<CourseDTO>> getCourses(Pageable pageable);

    ApiResponse<String> courseUpdate(CourseUpdateDTO courseUpdateDTO);

    ApiResponse<String> deleteCourse(Long id);

    Course get(Long id);


    ApiResponse<CourseRoadmapDTO> getRoadmap(Long id);
}

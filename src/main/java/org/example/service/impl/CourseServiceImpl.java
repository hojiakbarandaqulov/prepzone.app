package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;
import org.example.exp.AppBadException;
import org.example.model.Course;
import org.example.repository.CourseRepository;
import org.example.service.CourseService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<String> create(CourseCreateDTO course) {
        courseRepository.save(modelMapper.map(course, Course.class));
        return ApiResponse.ok("Course created successfully");
    }

    @Override
    public ApiResponse<CourseDTO> getById(Long id) {
        Course course = get(id);
        return ApiResponse.ok(modelMapper.map(course, CourseDTO.class));
    }

    public Course get(Long id) {
        return courseRepository.findById(id).orElseThrow(()->new AppBadException("Course not found"));
    }
}

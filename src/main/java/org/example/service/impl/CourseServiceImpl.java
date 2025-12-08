package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;
import org.example.dto.course.CourseRoadmapDTO;
import org.example.dto.course.CourseUpdateDTO;
import org.example.exp.AppBadException;
import org.example.model.Course;
import org.example.repository.CourseRepository;
import org.example.service.CourseService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;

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

    @Override
    public ApiResponse<Page<CourseDTO>> getCourses(Pageable pageable) {
       return ApiResponse.ok(courseRepository.findAllByDeletedFalse(pageable).map(courseDTO -> modelMapper.map(courseDTO, CourseDTO.class)));
    }

    @Override
    public ApiResponse<String> courseUpdate(CourseUpdateDTO courseUpdateDTO) {
        Course course=get(courseUpdateDTO.getId());
        modelMapper.map(courseUpdateDTO, course);
        courseRepository.save(course);
        return ApiResponse.ok("Course updated successfully");
    }

    @Override
    public ApiResponse<String> deleteCourse(Long id) {
        courseRepository.deleteCourse(id);
        return ApiResponse.ok("Course deleted successfully");
    }

    @Override
    public Course get(Long id) {
        return courseRepository.findByIdAndDeletedFalse(id).orElseThrow(()->new AppBadException("Course not found"));
    }

    @Override
    public ApiResponse<CourseRoadmapDTO> getRoadmap(Long id) {
        Course course = get(id);
        CourseRoadmapDTO courseDTO=new CourseRoadmapDTO();
        courseDTO.setRoadmap(course.getRoadmap());
        return ApiResponse.ok(courseDTO);
    }
}

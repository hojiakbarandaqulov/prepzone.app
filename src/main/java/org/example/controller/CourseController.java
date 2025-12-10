package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;
import org.example.dto.course.CourseRoadmapDTO;
import org.example.dto.course.CourseUpdateDTO;
import org.example.model.Course;
import org.example.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/course")
public class CourseController {
    private final CourseService courseService;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("create")
    public ApiResponse<String> createCourse(@RequestBody @Valid CourseCreateDTO course) {
        return courseService.create(course);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER', 'ROLE_ADMIN')")
    @GetMapping("/{id}")
    public ApiResponse<CourseDTO> getCourse(@PathVariable Long id) {
       return courseService.getById(id);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER', 'ROLE_ADMIN')")
    @GetMapping
    public ApiResponse<Page<CourseDTO>> getCourses(Pageable pageable){
        return courseService.getCourses(pageable);
    }

    @GetMapping("get/roadmap/{id}")
    public ApiResponse<CourseRoadmapDTO> getRoadmap(@PathVariable Long id){
        return courseService.getRoadmap(id);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("update")
    public ApiResponse<String> courseUpdate(@RequestBody @Valid CourseUpdateDTO courseUpdateDTO){
        return courseService.courseUpdate(courseUpdateDTO);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("{id}")
    public ApiResponse<String> courseDelete(@PathVariable Long id){
        return courseService.deleteCourse(id);
    }
}

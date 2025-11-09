package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseCreateDTO;
import org.example.dto.course.CourseDTO;
import org.example.model.Course;
import org.example.service.CourseService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("course")
public class CourseController {
    private final CourseService courseService;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("create")
    public ApiResponse<String> createCourse(@RequestBody @Valid CourseCreateDTO course) {
        return courseService.create(course);
    }

    @PreAuthorize("hasAnyRole('ROLE_USER', 'ROLE_ADMIN')")
    @GetMapping("get/{id}")
    public ApiResponse<CourseDTO> getCourse(@PathVariable Long id) {
       return courseService.getById(id);
    }
}

package org.example.controller;

import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.lesson.LessonCreateDTO;
import org.example.dto.lesson.LessonDTO;
import org.example.dto.lesson.UserLessonDTO;
import org.example.service.LessonService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/lesson")
public class LessonController {

    private final LessonService lessonService;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ApiResponse<String> createLesson(@RequestBody @Valid LessonCreateDTO lessonCreateDTO){
       return lessonService.create(lessonCreateDTO);
    }

    @PermitAll
    @GetMapping
    public ApiResponse<Page<LessonDTO>> getLessons(Pageable pageable){
        return lessonService.getLessons(pageable);
    }

    @PermitAll
    @GetMapping("{id}")
    public ApiResponse<LessonCreateDTO> getById(@PathVariable Long id){
        return lessonService.getById(id);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("update/{id}")
    public ApiResponse<LessonCreateDTO> updateLesson(@RequestBody @Valid LessonCreateDTO lessonCreateDTO, @PathVariable Long id){
        return lessonService.update(id,lessonCreateDTO);
    }

    @PermitAll
    @GetMapping("for/user/{courseId}")
    public ApiResponse<Page<UserLessonDTO>> getLessonsForUser(
            @PathVariable Long courseId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
       return lessonService.getLessonsForUser(courseId,page-1,size);
    }
}

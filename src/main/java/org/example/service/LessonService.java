package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.lesson.LessonCreateDTO;
import org.example.model.Lessons;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

public interface LessonService {

    ApiResponse<String> create(LessonCreateDTO lessonCreateDTO);

    ApiResponse<Page<LessonCreateDTO>> getLessons(Pageable pageable);

    ApiResponse<LessonCreateDTO> update(Long id,LessonCreateDTO lessonCreateDTO);

    Lessons get(Long id);
}

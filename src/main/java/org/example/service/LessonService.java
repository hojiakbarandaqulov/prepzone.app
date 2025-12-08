package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.lesson.LessonCreateDTO;
import org.example.dto.lesson.LessonDTO;
import org.example.dto.lesson.UserLessonDTO;
import org.example.model.Lessons;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

public interface LessonService {

    ApiResponse<String> create(LessonCreateDTO lessonCreateDTO);

    ApiResponse<Page<LessonDTO>> getLessons(Pageable pageable);

    ApiResponse<LessonCreateDTO> update(Long id,LessonCreateDTO lessonCreateDTO);

    Lessons get(Long id);

    ApiResponse<LessonCreateDTO> getById(Long id);

    ApiResponse<Page<UserLessonDTO>> getLessonsForUser(Long courseId, int page, int size);

}

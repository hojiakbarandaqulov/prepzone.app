package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseDTO;
import org.example.dto.lesson.LessonCreateDTO;
import org.example.exp.AppBadException;
import org.example.model.Course;
import org.example.model.Lessons;
import org.example.repository.LessonRepository;
import org.example.service.CourseService;
import org.example.service.LessonService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
@Slf4j
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final CourseService courseService;
    private final ModelMapper modelMapper;

    @Override
    public ApiResponse<String> create(LessonCreateDTO lessonCreateDTO) {
        Lessons lessons = new Lessons();
        lessons.setCourse(courseService.get(lessonCreateDTO.getCourseId()));

        modelMapper.typeMap(LessonCreateDTO.class, Lessons.class)
                .addMappings(mapper -> mapper.skip(Lessons::setId));
        modelMapper.map(lessonCreateDTO, lessons);
        lessonRepository.save(lessons);
        return ApiResponse.ok("Lesson created successfully");
    }

    @Override
    public ApiResponse<Page<LessonCreateDTO>> getLessons(Pageable pageable) {
        return ApiResponse.ok(lessonRepository.findAllByDeletedFalse(pageable)
                .map(lessonsDTO -> modelMapper.map(lessonsDTO, LessonCreateDTO.class)));
    }


    @Override
    public ApiResponse<LessonCreateDTO> update(Long id,LessonCreateDTO lessonCreateDTO) {
        Lessons lessons = get(id);
        modelMapper.map(lessonCreateDTO,lessons);
        Lessons save = lessonRepository.save(lessons);
        return ApiResponse.ok(modelMapper.map(save, LessonCreateDTO.class));
    }

    @Override
    public Lessons get(Long id) {
        return lessonRepository.findByIdAndDeletedFalse(id).orElseThrow(()->new AppBadException("Lesson not found"));
    }
}

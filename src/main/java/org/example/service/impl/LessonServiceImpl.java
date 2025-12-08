package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ApiResponse;
import org.example.dto.course.CourseDTO;
import org.example.dto.lesson.LessonCreateDTO;
import org.example.dto.lesson.LessonDTO;
import org.example.dto.lesson.UserLessonDTO;
import org.example.exp.AppBadException;
import org.example.model.Course;
import org.example.model.Lessons;
import org.example.model.UserCourseAccess;
import org.example.repository.LessonRepository;
import org.example.service.AuthService;
import org.example.service.CourseService;
import org.example.service.LessonService;
import org.example.service.UserCourseAccessService;
import org.example.util.SpringSecurityUtil;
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
    private final AuthService authService;
    private final UserCourseAccessService userCourseAccessService;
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
    public ApiResponse<Page<LessonDTO>> getLessons(Pageable pageable) {
        return ApiResponse.ok(lessonRepository.findAllByDeletedFalse(pageable)
                .map(lessonsDTO -> modelMapper.map(lessonsDTO, LessonDTO.class)));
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

    @Override
    public ApiResponse<LessonCreateDTO> getById(Long id) {
        Lessons lessons = get(id);
        LessonCreateDTO map = modelMapper.map(lessons, LessonCreateDTO.class);
        return ApiResponse.ok(map);
    }

    @Override
    public ApiResponse<Page<UserLessonDTO>> getLessonsForUser(Long courseId, int page, int size) {
        Long userId = SpringSecurityUtil.getProfileId();
        UserCourseAccess access = userCourseAccessService.getOrCreate(userId, courseId);
        int maxBlock = access.getMaxBlock() == null ? 1 : access.getMaxBlock();
        int maxVisible = maxBlock * 5;
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Lessons> lessonsPage = lessonRepository.findByCourseIdOrderByIdAsc(courseId, pageable);

        List<UserLessonDTO> dtoList = new LinkedList<>();
        int startIndex = page * size;
        List<Lessons> lessonsContent = lessonsPage.getContent();

        for (int i = 0; i < lessonsContent.size(); i++) {
            Lessons lesson = lessonsContent.get(i);
            int globalOrder = startIndex + i + 1;

            UserLessonDTO dto = new UserLessonDTO();
            dto.setId(lesson.getId());
            dto.setLessonName(lesson.getLessonName());

            if (globalOrder <= maxVisible) {
                dto.setLessonExplanation(lesson.getLessonExplanation());
                dto.setVideoLink(lesson.getVideoLink());
                dto.setLocked(false);
            } else {
                dto.setLessonExplanation(null);
                dto.setVideoLink(null);
                dto.setLocked(true);
            }
            dtoList.add(dto);
        }
        Page<UserLessonDTO> dtoPage = new PageImpl<>(dtoList, pageable, lessonsPage.getTotalElements());
        return ApiResponse.ok(dtoPage);
    }
}

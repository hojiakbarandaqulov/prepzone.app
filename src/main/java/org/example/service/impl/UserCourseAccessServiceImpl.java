package org.example.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.dto.user_course_access.UserCourseAccessDTO;
import org.example.model.Course;
import org.example.model.Profile;
import org.example.model.UserCourseAccess;
import org.example.repository.CourseRepository;
import org.example.repository.ProfileRepository;
import org.example.repository.UserCourseAccessRepository;
import org.example.service.UserCourseAccessService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserCourseAccessServiceImpl implements UserCourseAccessService {

    private final UserCourseAccessRepository accessRepository;
    private final ProfileRepository profileRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public UserCourseAccess getOrCreate(Long userId, Long courseId) {
        return accessRepository.findByUserIdAndCourseId(userId, courseId)
                .orElseGet(() -> {
                    Profile user = profileRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User topilmadi"));
                    Course course = courseRepository.findById(courseId)
                            .orElseThrow(() -> new RuntimeException("Course topilmadi"));

                    UserCourseAccess access = new UserCourseAccess();
                    access.setUser(user);
                    access.setCourse(course);
                    access.setMaxBlock(1);
                    return accessRepository.save(access);
                });
    }

    @Override
    public UserCourseAccessDTO setAccess(Long userId, Long courseId, Integer maxBlock) {
        UserCourseAccess access = getOrCreate(userId, courseId);
        access.setMaxBlock(maxBlock);
        accessRepository.save(access);
        UserCourseAccessDTO map = modelMapper.map(access, UserCourseAccessDTO.class);
        return map;
    }

    @Override
    public UserCourseAccessDTO increaseBlock(Long userId, Long courseId) {
        UserCourseAccess access = getOrCreate(userId, courseId);
        int current = access.getMaxBlock() == null ? 1 : access.getMaxBlock();
        access.setMaxBlock(current + 1);
        accessRepository.save(access);
        UserCourseAccessDTO map = modelMapper.map(access, UserCourseAccessDTO.class);
        return map;
    }
}

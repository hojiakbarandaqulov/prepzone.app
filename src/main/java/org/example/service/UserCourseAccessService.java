package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.user_course_access.UserCourseAccessDTO;
import org.example.model.UserCourseAccess;
import org.springframework.stereotype.Service;

public interface UserCourseAccessService {
    UserCourseAccess getOrCreate(Long userId, Long courseId);

    // Admin: maxBlock ni aniq qiymatga o'rnatish
    UserCourseAccessDTO setAccess(Long userId, Long courseId, Integer maxBlock);

    // Admin: navbatdagi 5 ta darsni ochish (blokni +1 qilish)
    UserCourseAccessDTO increaseBlock(Long userId, Long courseId);
}

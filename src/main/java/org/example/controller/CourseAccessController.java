package org.example.controller;

import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.user_course_access.UserCourseAccessDTO;
import org.example.model.UserCourseAccess;
import org.example.service.AuthService;
import org.example.service.UserCourseAccessService;
import org.example.util.JwtUtil;
import org.example.util.SpringSecurityUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/admin/course-access")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class CourseAccessController {

    private final UserCourseAccessService accessService;
    private final AuthService authService;

    // Max blokni qo'lda o'rnatish (masalan, 2 => 10 ta dars)
    @PostMapping("set")
    public ApiResponse<UserCourseAccessDTO> setAccess(
            @RequestParam Long userId,
            @RequestParam Long courseId,
            @RequestParam Integer maxBlock ) {
        UserCourseAccessDTO access = accessService.setAccess(userId, courseId, maxBlock);
        return ApiResponse.ok(access);
    }

    // Keyingi 5 ta darsni ochish (blokni +1)
    @PostMapping("/increase")
    public ApiResponse<UserCourseAccessDTO> increaseAccess(
            @RequestParam Long userId,
            @RequestParam Long courseId
    ) {
        UserCourseAccessDTO access = accessService.increaseBlock(userId, courseId);
        return ApiResponse.ok(access);
    }

    @GetMapping
    public ApiResponse<UserCourseAccess> getMyAccess(@RequestParam Long courseId) {
        Long id = SpringSecurityUtil.getId();
        UserCourseAccess access = accessService.getOrCreate(id, courseId);
        return ApiResponse.ok(access);
    }

}

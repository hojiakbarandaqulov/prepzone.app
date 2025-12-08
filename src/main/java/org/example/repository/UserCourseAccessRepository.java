package org.example.repository;

import org.example.model.UserCourseAccess;

import java.util.Optional;

public interface UserCourseAccessRepository extends BaseRepository<UserCourseAccess> {
    Optional<UserCourseAccess> findByUserIdAndCourseId(Long userId, Long courseId);

}

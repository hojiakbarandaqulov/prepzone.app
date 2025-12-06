package org.example.repository;

import jakarta.transaction.Transactional;
import org.example.model.Course;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface CourseRepository extends BaseRepository<Course> {

    @Modifying
    @Transactional
    @Query("update Course c set c.deleted=true where c.id=?1")
    void deleteCourse(Long id);
}

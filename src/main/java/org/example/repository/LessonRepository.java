package org.example.repository;

import org.example.model.Lessons;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LessonRepository extends BaseRepository<Lessons>{

    Page<Lessons> findByCourseIdOrderByIdAsc(Long courseId, Pageable pageable);
}

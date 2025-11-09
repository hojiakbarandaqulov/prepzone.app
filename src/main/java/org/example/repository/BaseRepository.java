package org.example.repository;

import org.example.model.base.BaseEntity;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity> extends JpaRepository<T, Long>, JpaSpecificationExecutor<T> {
    Optional<T> findByIdAndDeletedFalse(Long id);

    T trash(Long id);

    List<T> findAllNotDeleted();


    List<T> findAllByDeletedFalse();
    Page<T> findAllByDeletedFalse(Pageable pageable);

}



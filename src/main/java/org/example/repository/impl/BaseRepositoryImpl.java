package org.example.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.example.exp.AppBadException;
import org.example.model.base.BaseEntity;
import org.example.repository.BaseRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BaseRepositoryImpl<T extends BaseEntity> extends SimpleJpaRepository<T, Long> implements BaseRepository<T> {

    private final EntityManager entityManager;

    private final Specification<T> isNotDeletedSpecification =
            (root, query, cb) -> cb.equal(root.get("deleted"), false);

    public BaseRepositoryImpl(JpaEntityInformation<T, Long> entityInformation, EntityManager entityManager) {
        super(entityInformation, entityManager);
        this.entityManager = entityManager;
    }

    @Override
    public Optional<T> findByIdAndDeletedFalse(Long id) {
        Optional<T> entityOpt = findById(id);
        return entityOpt.filter(entity -> !entity.getDeleted());
    }



    @Transactional
    @Override
    public T trash(Long id) {
        Optional<T> entityOpt = findById(id);
        if (entityOpt.isPresent()) {
            T entity = entityOpt.get();
            entity.setDeleted(true);
            return save(entity);
        }
        return null;
    }

    @Override
    public List<T> findAllNotDeleted() {
        return findAll(isNotDeletedSpecification);
    }


    @Override
    public List<T> findAllByDeletedFalse() {
        return findAll(isNotDeletedSpecification);
    }

    @Override
    public Page<T> findAllByDeletedFalse(Pageable pageable) {
        return findAll(isNotDeletedSpecification, pageable);
    }

    @Transactional
    public List<T> trashList(List<Long> ids) {
        return ids.stream().map(this::trash).collect(Collectors.toList());
    }

    @Transactional
    public T saveAndRefresh(T entity) {
        T saved = save(entity);
        entityManager.refresh(saved);
        return saved;
    }
}

package org.example.repository;

import org.example.model.Attach;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AttachRepository extends JpaRepository<Attach, UUID> {

    Optional<Attach> findById(String id);
}

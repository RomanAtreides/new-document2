package dev.nazarenko.newdocument.repository;

import dev.nazarenko.newdocument.model.manager.Performer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PerformerRepository extends JpaRepository<Performer, UUID> {

    Optional<Performer> findByEmail(String username);
}

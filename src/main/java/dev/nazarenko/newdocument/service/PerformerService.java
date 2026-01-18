package dev.nazarenko.newdocument.service;

import dev.nazarenko.newdocument.model.manager.Performer;
import dev.nazarenko.newdocument.repository.PerformerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
public class PerformerService {

    private final PerformerRepository performerRepository;

    public PerformerService(PerformerRepository performerRepository) {
        this.performerRepository = performerRepository;
    }

    public Performer findPerformerById(UUID id) {
        Optional<Performer> optionalPerformer = performerRepository.findById(id);
        return optionalPerformer.orElseThrow(() -> new RuntimeException("Performer not found, id: " + id));
    }

    public void createPerformer(Performer performer) {
        Optional<Performer> optionalPerformer = performerRepository.findById(performer.getId());

        if (optionalPerformer.isPresent()) {
            throw new RuntimeException("Performer already exists");
        }
        performerRepository.save(performer);
        log.info("Performer created successfully");
    }
}

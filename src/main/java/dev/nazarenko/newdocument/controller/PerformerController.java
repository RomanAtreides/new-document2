package dev.nazarenko.newdocument.controller;

import dev.nazarenko.newdocument.model.manager.Performer;
import dev.nazarenko.newdocument.service.PerformerService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/performers")
public class PerformerController {

    private final PerformerService performerService;

    public PerformerController(PerformerService performerService) {
        this.performerService = performerService;
    }

    @GetMapping("/find/{id}")
    public Performer findPerformer(@PathVariable String id) {
        UUID uuid = UUID.fromString(id);
        return performerService.findPerformerById(uuid);
    }

    @GetMapping("/create")
    public void createPerformer(BCryptPasswordEncoder encoder) {
        Performer performer = new Performer(
                UUID.randomUUID(),
                "Performer1",
                "Test",
                "Test",
                "Position",
                "ToLastName",
                "ToPosition",
                "0-00",
                "test-performer1@email.com",
                encoder.encode("password"),
                "admin"
        );
        performerService.createPerformer(performer);
    }
}

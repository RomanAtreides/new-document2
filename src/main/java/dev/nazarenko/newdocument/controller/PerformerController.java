package dev.nazarenko.newdocument.controller;

import dev.nazarenko.newdocument.model.manager.Performer;
import dev.nazarenko.newdocument.service.PerformerService;
import org.springframework.web.bind.annotation.GetMapping;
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

    @GetMapping("/find")
    public Performer findPerformer() {
        UUID id = UUID.fromString("a3ce6fff-a19b-497a-9f47-a5eed489879a");
        return performerService.findPerformerById(id);
    }

    @GetMapping("/create")
    public void createPerformer() {
        Performer performer = new Performer(
                UUID.randomUUID(),
                "LastName",
                "FirstName",
                "FatherName",
                "Position",
                "ToLastName",
                "ToPosition",
                "0-00",
                "test-user@email.com",
                "password",
                "user"
        );
        performerService.createPerformer(performer);
    }
}

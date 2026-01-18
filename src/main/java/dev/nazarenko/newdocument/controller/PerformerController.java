package dev.nazarenko.newdocument.controller;

import dev.nazarenko.newdocument.model.manager.Performer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/performers")
public class PerformerController {

    @GetMapping
    public Performer getPerformer() {
        return new Performer(
                UUID.randomUUID(),
                "LastName",
                "FirstName",
                "FatherName",
                "Position",
                "ToLastName",
                "ToPosition",
                "0-00");
    }
}

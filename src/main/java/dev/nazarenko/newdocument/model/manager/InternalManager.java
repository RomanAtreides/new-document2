package dev.nazarenko.newdocument.model.manager;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "internal_managers")
public class InternalManager extends Employee {

    private String workshop;

    public String createAppeal() {
        return toPosition + " " + workshop;
    }
}

package dev.nazarenko.newdocument.model.manager;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@ToString
@MappedSuperclass
public class Employee implements Serializable {

    @Serial
    private final static long serialVersionUID = 3467788596538452393L;

    @Id
    @Column(nullable = false, updatable = false, columnDefinition = "uuid")
    protected UUID id;

    @Column(nullable = false)
    protected String lastName;

    @Column(nullable = false)
    protected String firstName;

    @Column(nullable = false)
    protected String fatherName;

    @Column(nullable = false)
    protected String position;

    @Column(nullable = false)
    protected String toLastName;

    @Column(nullable = false)
    protected String toPosition;

    @PrePersist
    private void ensureId() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }

    public String lastNameAndInitials() {
        return lastName + " " + firstName.charAt(0) + "." + fatherName.charAt(0) + ".";
    }

    public String toLastNameAndInitials() {
        return toLastName + " " + firstName.charAt(0) + "." + fatherName.charAt(0) + ".";
    }

    public String initialsAndLastName() {
        return firstName.charAt(0) + "." + fatherName.charAt(0) + ". " + lastName;
    }

    public String firstNameAndFatherName() {
        return firstName + " " + fatherName;
    }

    public String presentation() {
        return lastNameAndInitials() + " — " + position;
    }
}

package dev.nazarenko.newdocument.model.manager;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "performers")
public class Performer extends Employee {

    private String additionalPhoneNumber;

    public Performer() {
    }

    public Performer(
            UUID id,
            String lastName,
            String firstName,
            String fatherName,
            String position,
            String toLastName,
            String toPosition,
            String additionalPhoneNumber
    ) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.fatherName = fatherName;
        this.position = position;
        this.toLastName = toLastName;
        this.toPosition = toPosition;
        this.additionalPhoneNumber = additionalPhoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Performer performer = (Performer) o;

        return new EqualsBuilder().append(additionalPhoneNumber, performer.additionalPhoneNumber).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(additionalPhoneNumber).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("lastName", lastName)
                .append("firstName", firstName)
                .append("fatherName", fatherName)
                .append("position", position)
                .append("toLastName", toLastName)
                .append("toPosition", toPosition)
                .toString();
    }
}

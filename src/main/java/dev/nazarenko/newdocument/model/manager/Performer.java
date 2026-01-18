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
    private String email;
    private String password;
    private String roles;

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
            String additionalPhoneNumber,
            String email,
            String password,
            String roles
    ) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.fatherName = fatherName;
        this.position = position;
        this.toLastName = toLastName;
        this.toPosition = toPosition;
        this.additionalPhoneNumber = additionalPhoneNumber;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Performer performer = (Performer) o;

        return new EqualsBuilder()
                .append(additionalPhoneNumber, performer.additionalPhoneNumber)
                .append(email, performer.email)
                .append(password, performer.password)
                .append(roles, performer.roles)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(additionalPhoneNumber)
                .append(email)
                .append(password)
                .append(roles)
                .toHashCode();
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
                .append("additionalPhoneNumber", additionalPhoneNumber)
                .append("email", email)
                .append("password", password)
                .append("roles", roles)
                .toString();
    }
}

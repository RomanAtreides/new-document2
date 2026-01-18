package dev.nazarenko.newdocument.model.manager;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "foreign_managers")
public class ForeignManager extends Employee {

    private String company;

    private String email;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    public ForeignManager() {
    }

    public ForeignManager(
            UUID id,
            String lastName,
            String firstName,
            String fatherName,
            String position,
            String toLastName,
            String toPosition,
            String company,
            String email,
            Gender gender
    ) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.fatherName = fatherName;
        this.position = position;
        this.toLastName = toLastName;
        this.toPosition = toPosition;
        this.company = company;
        this.email = email;
        this.gender = gender;
    }

    @Override
    public String presentation() {
        return super.presentation() + " " + company;
    }

    public String getFullRespect() {
        String respect = "уважаемый";

        if (Gender.FEMALE.equals(gender)) {
            respect = "уважаемая";
        }
        return respect + " " + this.firstNameAndFatherName();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        ForeignManager that = (ForeignManager) o;

        return new EqualsBuilder()
                .append(this.lastName, that.lastName)
                .append(this.firstName, that.firstName)
                .append(this.fatherName, that.fatherName)
                .append(this.position, that.position)
                .append(this.toLastName, that.toLastName)
                .append(this.toPosition, that.toPosition)
                .append(this.company, that.company)
                .append(this.email, that.email)
                .append(this.gender, that.gender)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(this.lastName)
                .append(this.firstName)
                .append(this.fatherName)
                .append(this.position)
                .append(this.toLastName)
                .append(this.toPosition)
                .append(this.company)
                .append(this.email)
                .append(this.gender)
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
                .append("company", company)
                .append("email", email)
                .append("gender", gender)
                .toString();
    }
}

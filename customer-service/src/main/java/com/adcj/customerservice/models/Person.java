package com.adcj.customerservice.models;

import com.adcj.customerservice.exceptions.DomainValidationException;
import com.adcj.customerservice.models.enums.Gender;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(
        name = "person",
        uniqueConstraints = {@UniqueConstraint(name = "uk_person_identification", columnNames = "identification")}
)
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 6)
    private Gender gender;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false, length = 10)
    private String identification;

    @Column(nullable = false, length = 200)
    private String address;

    @Column(name = "phone_number", nullable = false, length = 10)
    private String phoneNumber;

    @Version
    @Column(nullable = false)
    private Long version;

    protected Person(String name, Gender gender, int age, String identification, String address, String phoneNumber) {
        this.name = requireText(name, "Name", 100);
        this.gender = validateGender(gender);
        this.age = validateAge(age);
        this.identification = requireText(identification, "Identification", 10);
        this.address = requireText(address, "Address", 200);
        this.phoneNumber = requireText(phoneNumber, "Phone number", 10);
    }

    protected static String requireText(String value, String field, int maxLength) {
        if (value == null || value.isEmpty()) {
            throw new DomainValidationException(field + " is required");
        }
        ;

        String normalized = value.strip();

        if (normalized.length() > maxLength) {
            throw new DomainValidationException(field + " exceeds maximum length of  " + maxLength);
        }

        return normalized;
    }

    private static Gender validateGender(Gender gender) {
        if (gender == null) {
            throw new DomainValidationException("Gender is required");
        }

        return gender;
    }

    private static int validateAge(int age) {
        if (age < 0) {
            throw new DomainValidationException("Age cannot be negative");
        }

        return age;
    }
}

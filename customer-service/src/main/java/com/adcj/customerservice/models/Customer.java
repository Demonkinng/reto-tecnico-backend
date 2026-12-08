package com.adcj.customerservice.models;

import com.adcj.customerservice.models.enums.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "customer")
@PrimaryKeyJoinColumn(name = "customer_id", referencedColumnName = "id")
public class Customer extends Person {
    @Getter(AccessLevel.NONE)
    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false)
    private boolean isActive;

    public Customer(String name, Gender gender, int age, String identification, String address, String phoneNumber, String password, boolean isActive) {
        super(name, gender, age, identification, address, phoneNumber);
        this.password = requireText(password, "Password", 255);
        this.isActive = isActive;
    }

    public void activate() {
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    public void changePassword(String newPassword) {
        this.password = requireText(newPassword, "Password", 255);
    }
}

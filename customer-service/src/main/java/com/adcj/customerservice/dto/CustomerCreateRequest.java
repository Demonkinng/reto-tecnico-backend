package com.adcj.customerservice.dto;

import com.adcj.customerservice.models.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CustomerCreateRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,

        @NotNull(message = "Gender is required")
        Gender gender,

        @NotNull(message = "Age is required")
        @PositiveOrZero(message = "Age cannot be negative")
        Integer age,

        @NotBlank(message = "Identification is required")
        @Size(max = 10, message = "Identification cannot exceed 10 characters")
        String identification,

        @NotBlank(message = "Address is required")
        @Size(max = 200, message = "Address cannot exceed 200 characters")
        String address,

        @NotBlank(message = "Phone number is required")
        @Size(max = 10, message = "Phone number cannot exceed 10 characters")
        String phoneNumber,

        @NotBlank(message = "Password is required")
        @Size(max = 100, message = "Password cannot exceed 100 characters")
        String password,

        @NotNull(message = "Active status is required")
        Boolean isActive
) {
}

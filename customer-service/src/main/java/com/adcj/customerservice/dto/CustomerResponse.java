package com.adcj.customerservice.dto;

import com.adcj.customerservice.models.enums.Gender;

import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String name,
        Gender gender,
        int age,
        String identification,
        String address,
        String phoneNumber,
        boolean isActive,
        Long version
) {
}

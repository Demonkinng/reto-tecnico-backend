package com.adcj.customerservice.mappers;

import com.adcj.customerservice.dto.CustomerResponse;
import com.adcj.customerservice.models.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getGender(),
                customer.getAge(),
                customer.getIdentification(),
                customer.getAddress(),
                customer.getPhoneNumber(),
                customer.isActive(),
                customer.getVersion()
        );
    }
}

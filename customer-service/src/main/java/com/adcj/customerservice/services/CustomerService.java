package com.adcj.customerservice.services;

import com.adcj.customerservice.dto.CustomerCreateRequest;
import com.adcj.customerservice.dto.CustomerResponse;
import com.adcj.customerservice.dto.CustomerUpdateRequest;
import com.adcj.customerservice.exceptions.DomainValidationException;
import com.adcj.customerservice.exceptions.DuplicateResourceException;
import com.adcj.customerservice.exceptions.ResourceNotFoundException;
import com.adcj.customerservice.mappers.CustomerMapper;
import com.adcj.customerservice.models.Customer;
import com.adcj.customerservice.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public CustomerResponse create(CustomerCreateRequest request) {
        String identification = request.identification().strip();

        if (customerRepository.existsByIdentification(identification)) {
            throw new DuplicateResourceException("Customer already exists");
        }

        Customer customer = new Customer(
                request.name(),
                request.gender(),
                request.age(),
                identification,
                request.address(),
                request.phoneNumber(),
                encodePassword(request.password()),
                request.isActive()
        );

        Customer savedCustomer = customerRepository.saveAndFlush(customer);

        return customerMapper.toResponse(savedCustomer);
    }

    public CustomerResponse findById(UUID id) {
        Customer customer = getCustomerOrThrow(id);
        return customerMapper.toResponse(customer);
    }

    public List<CustomerResponse> findAll() {
        return customerRepository.findAll().stream().map(customerMapper::toResponse).toList();
    }

    public CustomerResponse update(UUID id, CustomerUpdateRequest request) {
        Customer customer = getCustomerOrThrow(id);

        String identification = request.identification().strip();

        if (customerRepository.existsByIdentificationAndIdNot(identification, id)) {
            throw new DuplicateResourceException("Customer with the same identification already exists");
        }

        customer.updatePersonalInformation(
                request.name(),
                request.gender(),
                request.age(),
                identification,
                request.address(),
                request.phoneNumber()
        );

        if (request.password() != null) {
            customer.changePassword(encodePassword(request.password()));
        }

        if (request.isActive()) {
            customer.activate();
        } else {
            customer.deactivate();
        }

        customerRepository.flush();

        return customerMapper.toResponse(customer);
    }

    @Transactional
    public void delete(UUID id) {
        Customer customer = getCustomerOrThrow(id);
        customer.deactivate();
    }

    private Customer getCustomerOrThrow(UUID id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
    }

    private String encodePassword(String password) {
        if (password == null || password.isBlank()) {
            throw new DomainValidationException("Password is required");
        }

        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new DomainValidationException("Password must not exceed 72 bytes");
        }

        return passwordEncoder.encode(password);
    }
}
}

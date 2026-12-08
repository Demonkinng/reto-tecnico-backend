package com.adcj.customerservice.repositories;

import com.adcj.customerservice.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    Optional<Customer> findByIdentification(String identification);

    boolean existsByIdentification(String identification);

    boolean existsByIdentificationAndIdNot(String identification, UUID id);
}

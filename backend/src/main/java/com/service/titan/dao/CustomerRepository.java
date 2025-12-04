package com.service.titan.dao;

import com.service.titan.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {

    Optional<Customer> findByIdAndIsActiveAndIsDeleted(Long id, boolean isActive, boolean isDeleted);

    List<Customer> findByIsActiveAndIsDeleted(boolean isActive, boolean isDeleted);

    Optional<Customer> findByEmailOrPhoneAndIsActiveAndIsDeleted(String email, String phone, boolean isActive, boolean isDeleted);
}

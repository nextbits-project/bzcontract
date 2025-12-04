package com.service.titan.dao;

import com.service.titan.entity.ServiceMan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceManRepository extends JpaRepository<ServiceMan,Long> {
    Optional<ServiceMan> findByIdAndIsActiveAndIsDeleted(Long id, boolean isActive, boolean isDeleted);

    List<ServiceMan> findByIsActiveAndIsDeleted(boolean isActive, boolean isDeleted);
}

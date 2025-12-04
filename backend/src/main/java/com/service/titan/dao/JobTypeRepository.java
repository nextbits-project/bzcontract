package com.service.titan.dao;

import com.service.titan.entity.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobTypeRepository extends JpaRepository<JobType,Long> {

    Optional<JobType> findByIdAndIsActiveAndIsDeleted(Long id, boolean isActive, boolean isDeleted);

    List<JobType> findByIsActiveAndIsDeleted(boolean isActive, boolean isDeleted);
}

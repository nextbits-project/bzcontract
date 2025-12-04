package com.service.titan.dao;

import com.service.titan.entity.JobDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JobDetailRepository extends JpaRepository<JobDetail,Long> {

    Optional<JobDetail> findByIdAndIsActiveAndIsDeleted(Long id, boolean isActive, boolean isDeleted);

    List<JobDetail> findByIsActiveAndIsDeleted(boolean isActive, boolean isDeleted);
}

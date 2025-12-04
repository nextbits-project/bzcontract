package com.service.titan.dao;

import com.service.titan.entity.JobDetail;
import com.service.titan.entity.ServiceManJobDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ServiceManJobDetailRepository extends JpaRepository<ServiceManJobDetail,Long> {
    Optional<ServiceManJobDetail> findByJobDetailAndIsActiveAndIsDeleted(JobDetail jobDetail, boolean isActive, boolean isDeleted);
}

package com.service.titan.dao;

import com.service.titan.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByNameAndIsActiveAndIsDeleted(String serviceMan, boolean isActive, boolean isDeleted);

    boolean existsByName(String roleName);
}

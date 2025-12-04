package com.service.titan.dao;

import com.service.titan.entity.Role;
import com.service.titan.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole,Long> {

    Optional<UserRole> findByUserIdAndIsActiveAndIsDeleted(Integer id, boolean isActive, boolean isDeleted);

    List<UserRole> findByRoleIdAndIsActiveAndIsDeleted(Long id, boolean b, boolean b1);
}

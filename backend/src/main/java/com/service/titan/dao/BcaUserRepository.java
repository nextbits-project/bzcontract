package com.service.titan.dao;

import com.service.titan.entity.BcaUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BcaUserRepository extends JpaRepository<BcaUser,Long> {



    Optional<BcaUser> findByEmailAddress(String email);

    Boolean existsByPhone(String phone);

    Boolean existsByEmailAddress(String email);

    List<BcaUser> findByIdIn(List<Integer> customerUserIds);
}

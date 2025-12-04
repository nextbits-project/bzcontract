package com.service.titan.dao;

import com.service.titan.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice,Long> {

    Optional<Invoice> findByIdAndIsActiveAndIsDeleted(Long id, boolean b, boolean b1);

    List<Invoice> findAllByIsActiveAndIsDeleted(boolean b, boolean b1);
}

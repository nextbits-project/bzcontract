package com.service.titan.entity;

import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Invoice extends BaseModel {
    private String invoiceNumber;
    private Double amount;
    private String issueDate;
    private String dueDate;
    private String status;
}

package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class InvoiceRequestDto {
    private Long id;
    private String invoiceNumber;
    private Double amount;
    private String issueDate;
    private String dueDate;
    private String status;
}

package com.service.titan.dto.Response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceResponseDto {
    private Long id;
    private String invoiceNumber;
    private Double amount;
    private String issueDate;
    private String dueDate;
    private String status;
}

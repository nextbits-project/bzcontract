package com.service.titan.dto.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobDetailResponse {
    private Long id;
    private Long jobTypeId;
    private String jobTypeName;
    private Long customerId;
    private String customerName;
    private String description;
    private String priority;
    private String status;
    private String date;
    private String time;
    private Boolean isActive;
    private String ServiceName;
    private Long serviceId;
}

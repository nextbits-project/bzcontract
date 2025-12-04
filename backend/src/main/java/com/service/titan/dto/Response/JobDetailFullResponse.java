package com.service.titan.dto.Response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class JobDetailFullResponse {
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
    private String customerPhone;
    private String customerAddress;
    private String customerCity;
    private String customerState;
    private String customerZip;
    private Boolean completed;
    private String serviceAddress;
}

package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobDetailRequest {
    private Long id;
    private Long jobTypeId;
    private Long customerId;
    private String description;
    private String priority;
    private String status;
    private String date;
    private String time;

}

package com.service.titan.dto.Response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceManJobDetailResponse {
    private Long id;
    private Long serviceManId;
    private String serviceManName;
    private Long jobDetailId;
}

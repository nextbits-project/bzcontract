package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceManJobDetailRequest {
    private Long id;
    private Long serviceManId;
    private Long jobDetailId;
}

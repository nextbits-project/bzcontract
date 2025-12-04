package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobTypeRequest {
    private Long id;
    private String name;
    private String description;

}

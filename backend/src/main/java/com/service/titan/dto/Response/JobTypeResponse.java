package com.service.titan.dto.Response;

import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobTypeResponse {
    private Long id;
    private String name;
    private String description;
    private Long companyId;
    private String companyName;
}

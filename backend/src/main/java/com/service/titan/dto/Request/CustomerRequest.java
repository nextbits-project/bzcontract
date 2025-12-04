package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRequest {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String address;

    private JobDetailRequest jobDetailRequest;

}

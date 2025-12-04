package com.service.titan.dto.Request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ServiceManRequest {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private String technicianCode;
    private String specialization;
    private String skills;
    private String availabilityStatus; // AVAILABLE, BUSY, OFFLINE
    private String currentLocation;
    private Double rating; // e.g., 4.8
    private Integer experienceYears;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private Integer assignedJobsCount;
    private Integer completedJobsCount;
    private String notes;
}

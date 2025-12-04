package com.service.titan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class ServiceMan extends BaseModel {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String imageUrl;
    private String technicianCode;
    private String specialization;
    private String skills;
    private String availabilityStatus; // AVAILABLE, BUSY, OFFLINE
    private String currentLocation;
    private Double rating;
    private Integer experienceYears;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private Integer assignedJobsCount;
    private Integer completedJobsCount;
    private String notes;
    @ManyToOne
    @JoinColumn(name = "company_id")
    private BcaCompany company;

}

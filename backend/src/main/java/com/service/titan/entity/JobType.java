package com.service.titan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class JobType extends BaseModel{
    private String name;
    private String description;
    @ManyToOne
    @JoinColumn(name = "company_id")
    private BcaCompany company;

}

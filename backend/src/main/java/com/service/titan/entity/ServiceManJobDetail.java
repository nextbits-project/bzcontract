package com.service.titan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class ServiceManJobDetail extends BaseModel{
    @ManyToOne
    @JoinColumn(name = "service_man_id")
    private ServiceMan serviceMan;
    @ManyToOne
    @JoinColumn(name = "job_detail_id")
    private JobDetail jobDetail;
}

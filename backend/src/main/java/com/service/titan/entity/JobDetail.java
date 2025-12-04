package com.service.titan.entity;

import com.service.titan.enums.Enums;
import jakarta.persistence.*;
import lombok.*;
import org.joda.time.DateTime;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class JobDetail extends BaseModel{
    @ManyToOne
    @JoinColumn(name = "job_type_id")
    private JobType jobType;

    @ManyToOne
    @JoinColumn(name = "customer_Id")
    private Customer customer;

    private String description;

    @Enumerated(EnumType.STRING)
    private Enums.Priority priority;

    @Enumerated(EnumType.STRING)
    private Enums.Status status;

    private String date;

    private String time;

}

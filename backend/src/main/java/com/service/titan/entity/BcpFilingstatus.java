package com.service.titan.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name= "bcp_filingstatus")
public class BcpFilingstatus {

    @Id
    @Column(name= "FilingStatusID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer filingStatusId;

    @Column(name= "FilingStatus", length = 50)
    private String filingStatus;

    @Column(name= "Active")
    private Integer active;


    @OneToMany(mappedBy = "filingStatus")
    private Set<BcpEmployee> filingStatusBcpEmployees;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    public Integer getFilingStatusId() {
        return filingStatusId;
    }

    public void setFilingStatusId(final Integer filingStatusId) {
        this.filingStatusId = filingStatusId;
    }

    public String getFilingStatus() {
        return filingStatus;
    }

    public void setFilingStatus(final String filingStatus) {
        this.filingStatus = filingStatus;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(final Integer active) {
        this.active = active;
    }

    public Set<BcpEmployee> getFilingStatusBcpEmployees() {
        return filingStatusBcpEmployees;
    }

    public void setFilingStatusBcpEmployees(final Set<BcpEmployee> filingStatusBcpEmployees) {
        this.filingStatusBcpEmployees = filingStatusBcpEmployees;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

}

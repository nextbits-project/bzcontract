package com.service.titan.entity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name= "bcp_payrollperiod")
public class BcpPayrollperiod {

    @Id
    @Column(name= "PayrollPeriodID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer payrollPeriodId;

    @Column(name= "PayrollPeriod", length = 50)
    private String payrollPeriod;

    @Column(name= "Active")
    private Integer active;

    @OneToMany(mappedBy = "payrollPeriod")
    private Set<BcpEmployee> payrollPeriodBcpEmployees;

    @OneToMany(mappedBy = "payrollPeriod")
    private Set<BcpIncome> payrollPeriodBcpIncomes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    public Integer getPayrollPeriodId() {
        return payrollPeriodId;
    }

    public void setPayrollPeriodId(final Integer payrollPeriodId) {
        this.payrollPeriodId = payrollPeriodId;
    }

    public String getPayrollPeriod() {
        return payrollPeriod;
    }

    public void setPayrollPeriod(final String payrollPeriod) {
        this.payrollPeriod = payrollPeriod;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(final Integer active) {
        this.active = active;
    }

    public Set<BcpEmployee> getPayrollPeriodBcpEmployees() {
        return payrollPeriodBcpEmployees;
    }

    public void setPayrollPeriodBcpEmployees(final Set<BcpEmployee> payrollPeriodBcpEmployees) {
        this.payrollPeriodBcpEmployees = payrollPeriodBcpEmployees;
    }

    public Set<BcpIncome> getPayrollPeriodBcpIncomes() {
        return payrollPeriodBcpIncomes;
    }

    public void setPayrollPeriodBcpIncomes(final Set<BcpIncome> payrollPeriodBcpIncomes) {
        this.payrollPeriodBcpIncomes = payrollPeriodBcpIncomes;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

}

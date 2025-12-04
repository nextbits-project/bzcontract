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
@Table(name= "bcp_employeetype")
public class BcpEmployeetype {

    @Id
    @Column(name= "EmployeeTypeID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer employeeTypeId;

    @Column(name= "EmployeeType", length = 50)
    private String employeeType;

    @Column(name= "Active")
    private Integer active;

    @OneToMany(mappedBy = "employeeType")
    private Set<BcpEmployee> employeeTypeBcpEmployees;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @OneToMany(mappedBy = "employeeType")
    private Set<BcpIncome> employeeTypeBcpIncomes;

    public Integer getEmployeeTypeId() {
        return employeeTypeId;
    }

    public void setEmployeeTypeId(final Integer employeeTypeId) {
        this.employeeTypeId = employeeTypeId;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public void setEmployeeType(final String employeeType) {
        this.employeeType = employeeType;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(final Integer active) {
        this.active = active;
    }

    public Set<BcpEmployee> getEmployeeTypeBcpEmployees() {
        return employeeTypeBcpEmployees;
    }

    public void setEmployeeTypeBcpEmployees(final Set<BcpEmployee> employeeTypeBcpEmployees) {
        this.employeeTypeBcpEmployees = employeeTypeBcpEmployees;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    public Set<BcpIncome> getEmployeeTypeBcpIncomes() {
        return employeeTypeBcpIncomes;
    }

    public void setEmployeeTypeBcpIncomes(final Set<BcpIncome> employeeTypeBcpIncomes) {
        this.employeeTypeBcpIncomes = employeeTypeBcpIncomes;
    }

}

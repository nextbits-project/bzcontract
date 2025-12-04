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
@Table(name= "bca_lead_category")
public class BcaLeadCategory {

    @Id
    @Column(name= "LeadCategoryID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leadCategoryId;

    @Column(name= "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @OneToMany(mappedBy = "leadCategory")
    private Set<BcaLead> leadCategoryBcaLeads;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;
    
    @Column(name="Active")
    private Boolean active;
    
    @Column(name="IsDefault")
    private Boolean isDefault;
    

    public Integer getLeadCategoryId() {
        return leadCategoryId;
    }

    public void setLeadCategoryId(final Integer leadCategoryId) {
        this.leadCategoryId = leadCategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public Set<BcaLead> getLeadCategoryBcaLeads() {
        return leadCategoryBcaLeads;
    }

    public void setLeadCategoryBcaLeads(final Set<BcaLead> leadCategoryBcaLeads) {
        this.leadCategoryBcaLeads = leadCategoryBcaLeads;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Boolean getIsDefault() {
		return isDefault;
	}

	public void setIsDefault(Boolean isDefault) {
		this.isDefault = isDefault;
	}

}

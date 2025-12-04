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
@Table(name= "bca_lead_source")
public class BcaLeadSource {

    @Id
    @Column(name= "LeadSourceID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leadSourceId;

    @Column(name= "Name")
    private String name;

    @Column(name = "Description")
    private String description;

    @OneToMany(mappedBy = "leadSource")
    private Set<BcaLead> leadSourceBcaLeads;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @Column(name="Active")
    private Boolean active;
    
    @Column(name="IsDefault")
    private Boolean isDefault;
    
    public Integer getLeadSourceId() {
        return leadSourceId;
    }

    public void setLeadSourceId(final Integer leadSourceId) {
        this.leadSourceId = leadSourceId;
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

    public Set<BcaLead> getLeadSourceBcaLeads() {
        return leadSourceBcaLeads;
    }

    public void setLeadSourceBcaLeads(final Set<BcaLead> leadSourceBcaLeads) {
        this.leadSourceBcaLeads = leadSourceBcaLeads;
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

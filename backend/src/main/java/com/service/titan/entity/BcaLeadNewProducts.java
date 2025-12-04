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
@Table(name= "bca_lead_products")
public class BcaLeadNewProducts {

    @Id
    @Column(name = "LeadProductsID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer leadProductsId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "LeadID")
    private BcaLeadNew lead;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InventoryID")
    private BcaIteminventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @Column(name="Active")
    private Boolean active;
    
    @Column(name="IsDefault")
    private Boolean isDefault;
    
    
    public Integer getLeadProductsId() {
        return leadProductsId;
    }

    public void setLeadProductsId(final Integer leadProductsId) {
        this.leadProductsId = leadProductsId;
    }

    public BcaLeadNew getLead() {
        return lead;
    }

    public void setLead(final BcaLeadNew lead) {
        this.lead = lead;
    }

    public BcaIteminventory getInventory() {
        return inventory;
    }

    public void setInventory(final BcaIteminventory inventory) {
        this.inventory = inventory;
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

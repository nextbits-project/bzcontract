package com.service.titan.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name= "bca_clientcategory")
public class BcaClientcategory {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CVCategoryID")
    private Integer cvcategoryId;

    @Column(name = "Name", length = 50)
    private String name;

    @Column(name = "Active")
    private Integer active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @Column(name = "IsDefault")
	private Boolean isDefault;
    
    @OneToMany(mappedBy = "cvcategory")
    private Set<StorageClientvendor> cvcategoryStorageClientvendors;

    public Integer getCvcategoryId() {
        return cvcategoryId;
    }

    public void setCvcategoryId(final Integer cvcategoryId) {
        this.cvcategoryId = cvcategoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(final Integer active) {
        this.active = active;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    public Set<StorageClientvendor> getCvcategoryStorageClientvendors() {
        return cvcategoryStorageClientvendors;
    }

    public void setCvcategoryStorageClientvendors(
            final Set<StorageClientvendor> cvcategoryStorageClientvendors) {
        this.cvcategoryStorageClientvendors = cvcategoryStorageClientvendors;
    }

	public Boolean getIsDefault() {
		return isDefault;
	}

	public void setIsDefault(Boolean isDefault) {
		this.isDefault = isDefault;
	}

    
}

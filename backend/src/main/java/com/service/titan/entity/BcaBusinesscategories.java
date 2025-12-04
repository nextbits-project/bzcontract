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
@Table(name= "bca_businesscategories")
public class BcaBusinesscategories {

    @Id
    @Column(name= "CategoryID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryId;

    @Column(name= "Name", length = 50)
    private String name;

    @Column(name= "CateNumber", length = 100)
    private String cateNumber;

    @Column(name= "Parent", length = 50)
    private String parent;

    @Column(name = "Description")
    private String description;

    @Column(name = "BudgetCategoryID")
    private Integer budgetCategoryId;

    @Column(name = "isActive")
    private Boolean isActive;

    @Column(name = "BusinessTypeID")
    private Integer businessTypeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CategoryTypeID")
    private BcaCategorytype categoryType;

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(final Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public String getCateNumber() {
        return cateNumber;
    }

    public void setCateNumber(final String cateNumber) {
        this.cateNumber = cateNumber;
    }

    public String getParent() {
        return parent;
    }

    public void setParent(final String parent) {
        this.parent = parent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(final String description) {
        this.description = description;
    }

    public Integer getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(final Integer budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public Integer getBusinessTypeId() {
        return businessTypeId;
    }

    public void setBusinessTypeId(final Integer businessTypeId) {
        this.businessTypeId = businessTypeId;
    }

    public BcaCategorytype getCategoryType() {
        return categoryType;
    }

    public void setCategoryType(final BcaCategorytype categoryType) {
        this.categoryType = categoryType;
    }

}

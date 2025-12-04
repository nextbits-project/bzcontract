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
@Table(name= "bca_categorytype")
public class BcaCategorytype {

    @Id
    @Column(name= "CategoryTypeID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer categoryTypeId;

    @Column(name= "CategoryTypeName", length = 50)
    private String categoryTypeName;

    @Column(name= "IsActive")
    private Boolean isActive;

   @OneToMany(mappedBy = "categoryType")
   private Set<BcaBusinesscategories> categoryTypeBcaBusinesscategoriess;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    public Integer getCategoryTypeId() {
        return categoryTypeId;
    }

    public void setCategoryTypeId(final Integer categoryTypeId) {
        this.categoryTypeId = categoryTypeId;
    }

    public String getCategoryTypeName() {
        return categoryTypeName;
    }

    public void setCategoryTypeName(final String categoryTypeName) {
        this.categoryTypeName = categoryTypeName;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(final Boolean isActive) {
        this.isActive = isActive;
    }

    public Set<BcaBusinesscategories> getCategoryTypeBcaBusinesscategoriess() {
        return categoryTypeBcaBusinesscategoriess;
    }

    public void setCategoryTypeBcaBusinesscategoriess(
            final Set<BcaBusinesscategories> categoryTypeBcaBusinesscategoriess) {
        this.categoryTypeBcaBusinesscategoriess = categoryTypeBcaBusinesscategoriess;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

}

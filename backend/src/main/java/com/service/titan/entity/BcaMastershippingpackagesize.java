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
@Table(name= "bca_mastershippingpackagesize")
public class BcaMastershippingpackagesize {

    @Id
    @Column(name= "PackageSizeID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer packageSizeId;

    @Column(name= "Name", length = 50)
    private String name;

    @Column(name= "Active")
    private Integer active;

    @OneToMany(mappedBy = "packageSize")
    private Set<BcaShippingservice> packageSizeBcaShippingservices;

    public Integer getPackageSizeId() {
        return packageSizeId;
    }

    public void setPackageSizeId(final Integer packageSizeId) {
        this.packageSizeId = packageSizeId;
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

    public Set<BcaShippingservice> getPackageSizeBcaShippingservices() {
        return packageSizeBcaShippingservices;
    }

    public void setPackageSizeBcaShippingservices(
            final Set<BcaShippingservice> packageSizeBcaShippingservices) {
        this.packageSizeBcaShippingservices = packageSizeBcaShippingservices;
    }

}

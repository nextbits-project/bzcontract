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
@Table(name="bca_refundreason")
public class BcaRefundreason {

    @Id
    @Column(name="ReasonID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reasonId;

    @Column(name="RefundReason", length = 50)
    private String refundReason;

    @Column(name="Active")
    private Integer active;

    @Column(name="IsDefaultReason")
    private Boolean isDefaultReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

   

    public Integer getReasonId() {
        return reasonId;
    }

    public void setReasonId(final Integer reasonId) {
        this.reasonId = reasonId;
    }

    public String getRefundReason() {
        return refundReason;
    }

    public void setRefundReason(final String refundReason) {
        this.refundReason = refundReason;
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(final Integer active) {
        this.active = active;
    }

    public Boolean getIsDefaultReason() {
        return isDefaultReason;
    }

    public void setIsDefaultReason(final Boolean isDefaultReason) {
        this.isDefaultReason = isDefaultReason;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    

}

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
@Table(name= "bizcal_reminder")
public class BizcalReminder {

    @Id
    @Column(name= "ID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name= "BillingType", length = 100)
    private String billingType;

    @Column(name= "PaymentDueDay")
    private Integer paymentDueDay;

    @Column(name= "IsNotify")
    private Boolean isNotify;

    @Column(name= "NotifyDays")
    private Integer notifyDays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    public Integer getId() {
        return id;
    }

    public void setId(final Integer id) {
        this.id = id;
    }

    public String getBillingType() {
        return billingType;
    }

    public void setBillingType(final String billingType) {
        this.billingType = billingType;
    }

    public Integer getPaymentDueDay() {
        return paymentDueDay;
    }

    public void setPaymentDueDay(final Integer paymentDueDay) {
        this.paymentDueDay = paymentDueDay;
    }

    public Boolean getIsNotify() {
        return isNotify;
    }

    public void setIsNotify(final Boolean isNotify) {
        this.isNotify = isNotify;
    }

    public Integer getNotifyDays() {
        return notifyDays;
    }

    public void setNotifyDays(final Integer notifyDays) {
        this.notifyDays = notifyDays;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

}

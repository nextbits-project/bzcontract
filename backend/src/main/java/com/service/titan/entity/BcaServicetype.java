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
@Table(name="bca_servicetype")
public class BcaServicetype {

    @Id
    @Column(name="ServiceID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer serviceId;

    @Column(name="ServiceName", length = 50)
    private String serviceName;

    @Column(name="ServiceBillingDate", length = 50)
    private String serviceBillingDate;

    @Column(name="isUseBillCycle")
    private Integer isUseBillCycle;

    @Column(name="ActiveFlag")
    private Integer activeFlag;

    @OneToMany(mappedBy = "service")
    private Set<BcaBill> serviceBcaBills;

    @OneToMany(mappedBy = "service")
    private Set<BcaRecentbills> serviceBcaRecentbillss;

    @OneToMany(mappedBy = "service")
    private Set<BcaRecurrentpayment> serviceBcaRecurrentpayments;

    @OneToMany(mappedBy = "service")
    private Set<BcaRecurrentpaymentplan> serviceBcaRecurrentpaymentplans;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InventoryID")
    private BcaIteminventory inventory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InvoiceStyleID")
    private BcaInvoicestyle invoiceStyle;

    @OneToMany(mappedBy = "service")
    private Set<StorageInvoice> serviceStorageInvoices;

    public Integer getServiceId() {
        return serviceId;
    }

    public void setServiceId(final Integer serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(final String serviceName) {
        this.serviceName = serviceName;
    }

    public String getServiceBillingDate() {
        return serviceBillingDate;
    }

    public void setServiceBillingDate(final String serviceBillingDate) {
        this.serviceBillingDate = serviceBillingDate;
    }

    public Integer getIsUseBillCycle() {
        return isUseBillCycle;
    }

    public void setIsUseBillCycle(final Integer isUseBillCycle) {
        this.isUseBillCycle = isUseBillCycle;
    }

    public Integer getActiveFlag() {
        return activeFlag;
    }

    public void setActiveFlag(final Integer activeFlag) {
        this.activeFlag = activeFlag;
    }

    public Set<BcaBill> getServiceBcaBills() {
        return serviceBcaBills;
    }

    public void setServiceBcaBills(final Set<BcaBill> serviceBcaBills) {
        this.serviceBcaBills = serviceBcaBills;
    }

    public Set<BcaRecentbills> getServiceBcaRecentbillss() {
        return serviceBcaRecentbillss;
    }

    public void setServiceBcaRecentbillss(final Set<BcaRecentbills> serviceBcaRecentbillss) {
        this.serviceBcaRecentbillss = serviceBcaRecentbillss;
    }

    public Set<BcaRecurrentpayment> getServiceBcaRecurrentpayments() {
        return serviceBcaRecurrentpayments;
    }

    public void setServiceBcaRecurrentpayments(
            final Set<BcaRecurrentpayment> serviceBcaRecurrentpayments) {
        this.serviceBcaRecurrentpayments = serviceBcaRecurrentpayments;
    }

    public Set<BcaRecurrentpaymentplan> getServiceBcaRecurrentpaymentplans() {
        return serviceBcaRecurrentpaymentplans;
    }

    public void setServiceBcaRecurrentpaymentplans(
            final Set<BcaRecurrentpaymentplan> serviceBcaRecurrentpaymentplans) {
        this.serviceBcaRecurrentpaymentplans = serviceBcaRecurrentpaymentplans;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    public BcaIteminventory getInventory() {
        return inventory;
    }

    public void setInventory(final BcaIteminventory inventory) {
        this.inventory = inventory;
    }

    public BcaInvoicestyle getInvoiceStyle() {
        return invoiceStyle;
    }

    public void setInvoiceStyle(final BcaInvoicestyle invoiceStyle) {
        this.invoiceStyle = invoiceStyle;
    }

    public Set<StorageInvoice> getServiceStorageInvoices() {
        return serviceStorageInvoices;
    }

    public void setServiceStorageInvoices(final Set<StorageInvoice> serviceStorageInvoices) {
        this.serviceStorageInvoices = serviceStorageInvoices;
    }

}

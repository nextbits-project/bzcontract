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
@Table(name= "bca_ordertemplate")
public class BcaOrdertemplate {

    @Id
    @Column(name = "OrderID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @Column(name= "TemplatePath")
    private String templatePath;

    @Column(name= "TemplateName")
    private String templateName;

    @Column(name= "ActiveData")
    private Integer activeData;

    @Column(name= "DefaultValue")
    private Boolean defaultValue;

    @OneToMany(mappedBy = "orderid")
    private Set<BcaCart> orderidBcaCarts;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    @OneToMany(mappedBy = "orderid")
    private Set<StorageCart> orderidStorageCarts;

    @OneToMany(mappedBy = "orderid")
    private Set<StorageInvoice> orderidStorageInvoices;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(final Integer orderId) {
        this.orderId = orderId;
    }

    public String getTemplatePath() {
        return templatePath;
    }

    public void setTemplatePath(final String templatePath) {
        this.templatePath = templatePath;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(final String templateName) {
        this.templateName = templateName;
    }

    public Integer getActiveData() {
        return activeData;
    }

    public void setActiveData(final Integer activeData) {
        this.activeData = activeData;
    }

    public Boolean getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(final Boolean defaultValue) {
        this.defaultValue = defaultValue;
    }

    public Set<BcaCart> getOrderidBcaCarts() {
        return orderidBcaCarts;
    }

    public void setOrderidBcaCarts(final Set<BcaCart> orderidBcaCarts) {
        this.orderidBcaCarts = orderidBcaCarts;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    public Set<StorageCart> getOrderidStorageCarts() {
        return orderidStorageCarts;
    }

    public void setOrderidStorageCarts(final Set<StorageCart> orderidStorageCarts) {
        this.orderidStorageCarts = orderidStorageCarts;
    }

    public Set<StorageInvoice> getOrderidStorageInvoices() {
        return orderidStorageInvoices;
    }

    public void setOrderidStorageInvoices(final Set<StorageInvoice> orderidStorageInvoices) {
        this.orderidStorageInvoices = orderidStorageInvoices;
    }

}

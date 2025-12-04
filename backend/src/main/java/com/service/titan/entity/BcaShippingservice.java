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
@Table(name="bca_shippingservice")
public class BcaShippingservice {

    @Id
    @Column(name="ShippingServiceID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer shippingServiceId;

    @Column(name="HandlingFee")
    private Double handlingFee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ContainerID")
    private BcaMastershippingcontainer container;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MailTypeID")
    private BcaMastershippingmailtype mailType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PackageSizeID")
    private BcaMastershippingpackagesize packageSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ShipCarrierID")
    private BcaShipcarrier shipCarrier;

    public Integer getShippingServiceId() {
        return shippingServiceId;
    }

    public void setShippingServiceId(final Integer shippingServiceId) {
        this.shippingServiceId = shippingServiceId;
    }

    public Double getHandlingFee() {
        return handlingFee;
    }

    public void setHandlingFee(final Double handlingFee) {
        this.handlingFee = handlingFee;
    }

    public BcaMastershippingcontainer getContainer() {
        return container;
    }

    public void setContainer(final BcaMastershippingcontainer container) {
        this.container = container;
    }

    public BcaMastershippingmailtype getMailType() {
        return mailType;
    }

    public void setMailType(final BcaMastershippingmailtype mailType) {
        this.mailType = mailType;
    }

    public BcaMastershippingpackagesize getPackageSize() {
        return packageSize;
    }

    public void setPackageSize(final BcaMastershippingpackagesize packageSize) {
        this.packageSize = packageSize;
    }

    public BcaShipcarrier getShipCarrier() {
        return shipCarrier;
    }

    public void setShipCarrier(final BcaShipcarrier shipCarrier) {
        this.shipCarrier = shipCarrier;
    }

}

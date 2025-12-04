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
@Table(name= "bca_inventoryassembly")
public class BcaInventoryassembly {

    @Id
    @Column(name= "KitID", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer kitId;

    @Column(name= "Qty")
    private Integer qty;

    @Column(name= "Cost")
    private Double cost;

    @Column(name= "Total")
    private Double total;

    @Column(name= "ReservedQty")
    private Integer reservedQty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "InventoryID")
    private BcaIteminventory inventory;

    public Integer getKitId() {
        return kitId;
    }

    public void setKitId(final Integer kitId) {
        this.kitId = kitId;
    }

    public Integer getQty() {
        return qty;
    }

    public void setQty(final Integer qty) {
        this.qty = qty;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(final Double cost) {
        this.cost = cost;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(final Double total) {
        this.total = total;
    }

    public Integer getReservedQty() {
        return reservedQty;
    }

    public void setReservedQty(final Integer reservedQty) {
        this.reservedQty = reservedQty;
    }

    public BcaIteminventory getInventory() {
        return inventory;
    }

    public void setInventory(final BcaIteminventory inventory) {
        this.inventory = inventory;
    }

}

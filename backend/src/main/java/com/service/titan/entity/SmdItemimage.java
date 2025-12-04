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
@Table(name= "smd_itemgroupprice")
public class SmdItemimage {

    @Id
    @Column(name= "ItemImageId", nullable = false, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer itemImageId;

    @Column(name= "InventoryId", length = 50)
    private String inventoryId;

    @Column(name= "Image", length = 100)
    private String image;

    @Column(name= "TitleImage")
    private Boolean titleImage;

    @Column(name= "IsDeleted")
    private Boolean isDeleted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyId")
    private BcaCompany company;

    @OneToMany(mappedBy = "itemImage")
    private Set<SmdIteminventoryinfo> itemImageSmdIteminventoryinfos;

    public Integer getItemImageId() {
        return itemImageId;
    }

    public void setItemImageId(final Integer itemImageId) {
        this.itemImageId = itemImageId;
    }

    public String getInventoryId() {
        return inventoryId;
    }

    public void setInventoryId(final String inventoryId) {
        this.inventoryId = inventoryId;
    }

    public String getImage() {
        return image;
    }

    public void setImage(final String image) {
        this.image = image;
    }

    public Boolean getTitleImage() {
        return titleImage;
    }

    public void setTitleImage(final Boolean titleImage) {
        this.titleImage = titleImage;
    }

    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(final Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

    public Set<SmdIteminventoryinfo> getItemImageSmdIteminventoryinfos() {
        return itemImageSmdIteminventoryinfos;
    }

    public void setItemImageSmdIteminventoryinfos(
            final Set<SmdIteminventoryinfo> itemImageSmdIteminventoryinfos) {
        this.itemImageSmdIteminventoryinfos = itemImageSmdIteminventoryinfos;
    }

}

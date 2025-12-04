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
@Table(name="bca_ruleconditions")
public class BcaRuleconditions {

    @Id
    @Column(name="RuleName", nullable = false, updatable = false, length = 50)
    private String ruleName;

    @Column(name="ConditionField", length = 25)
    private String conditionField;

    @Column(name="OperatorName", length = 25)
    private String operatorName;

    @Column(name="OperatorValue", length = 25)
    private String operatorValue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CompanyID")
    private BcaCompany company;

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(final String ruleName) {
        this.ruleName = ruleName;
    }

    public String getConditionField() {
        return conditionField;
    }

    public void setConditionField(final String conditionField) {
        this.conditionField = conditionField;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(final String operatorName) {
        this.operatorName = operatorName;
    }

    public String getOperatorValue() {
        return operatorValue;
    }

    public void setOperatorValue(final String operatorValue) {
        this.operatorValue = operatorValue;
    }

    public BcaCompany getCompany() {
        return company;
    }

    public void setCompany(final BcaCompany company) {
        this.company = company;
    }

}

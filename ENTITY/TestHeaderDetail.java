package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "test_header_detail",schema = "qc")
public class TestHeaderDetail extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_header_detail_id")
    private Long testHeaderDetailId;

    @Column(name = "test_header_detail_key", nullable = false)
    private String testHeaderDetailKey;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "product_characteristic_id", nullable = false)
    private Long productCharacteristicId;

    @Column(name = "uom_id",nullable = false)
    private Long uomId;

    @Column(name = "sequence_no",nullable = false)
    private Long sequenceNo;

    @Column(name = "calculation_type",nullable = false)
    private String calculationType;

    @Column(name = "test_header_id",nullable = false)
    private Long testHeaderId;

    @Column(name = "lower_limit")
    private String lowerLimit;

    @Column(name = "upper_limit")
    private String upperLimit;

    @Column(name = "fixed_value")
    private Long fixedValue;

    @Column(name = "lower_limit_value")
    private Long lowerLimitValue;

    @Column(name = "upper_limit_value")
    private Long upperLimitValue;

    @Transient
    private String uomName;

    @Transient
    private String productCharacteristicName;
}
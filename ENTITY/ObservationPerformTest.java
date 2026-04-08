package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "observation_perform_test", schema = "qc")
public class ObservationPerformTest extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "observation_perform_test_id", nullable = false)
    private Long observationPerformTestId;

    @Column(name = "observation_id")
    private Long observationId;

    @Column(name = "test_id")
    private Long testId;

    @Column(name = "sequence_id")
    private Long sequenceId;

    @Column(name = "product_characteristic_id")
    private Long productCharacteristicId;

    @Column(name = "allow_value")
    private String allowValue;

    @Column(name = "actual_value")
    private String actualValue;

    @Column(name = "difference")
    private String difference;

    @Column(name = "result")
    private String result;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "status")
    private String status;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "test_header_detail_id")
    private Long testHeaderDetailId;

    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_type_id")
    private Long productTypeId;

    @Transient
    private TestHeader testHeader;
}
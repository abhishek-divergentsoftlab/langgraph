package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "test_observation",schema = "qc")
public class TestObservation extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_observation_id")
    private Long testObservationId;

    @Column(name = "product_id")
    private Long productId;

    @Column(name = "scheduler_id")
    private Long schedulerId;

    @Column(name = "inventory_item_id")
    private Long inventoryItemId;

    @Column(name = "facility_id")
    private Long facilityId;

    @Column(name = "status")
    private String status;

    @Column(name = "description")
    private String description;

    @Column(name = "result")
    private String result;

    @Column(name = "test_type")
    private String testType;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "qc_inspector_user_id")
    private Long qcInspectorUserId;

    @Column(name = "test_start_date")
    private LocalDateTime testStartDate;

    @Column(name = "test_complition date")
    private LocalDateTime testComplitionDate;

    @Column(name = "order_id")
    private Long orderId;

    @Transient
    private String productName;

    @Transient
    private String facilityName;

    @Transient
    private String inventoryName;

    @Transient
    private String qcInspectorName;

    @Column(name = "product_type_id")
    private Long productTypeId;

    @Transient
    private Panel panel;

    @Transient
    private Map<String, List<TestHeader>> testTypeMap;

    @Transient
    private List<ObservationPerformTest> observationPerformTests;
}
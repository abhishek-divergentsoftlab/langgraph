package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "test_scheduler",schema = "qc")
public class TestScheduler extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_scheduler_id", nullable = false)
    private Long testSchedulerId;

    @Column(name = "test_scheduler_key", nullable = false, length = 500)
    private String testSchedulerKey;

    @Column(name = "scheduler_type", nullable = false, length = 500)
    private String schedulerType;

    @Column(name = "frequency")
    private Long frequency;

    @Column(name = "hour")
    private Long hour;

    @Column(name = "minute")
    private Long minute;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "facility_id", nullable = false)
    private Long facilityId;

    @Column(name = "day")
    private String day;

    @Column(name = "status")
    private String status;

    @Transient
    private String productCharacteristicName;

    @Column(name = "qc_inspector_user_id")
    private Long qcInspectorUserId;

    //add column for changes
    @Column(name = "test_on_type")
    private String testOnType;

    @Column(name = "productId")
    private Long productId;

    @Column(name = "productTypeId")
    private Long productTypeId;

    @Transient
    private String productName;

    @Transient
    private String productTypeName;

    @Transient
    private String facilityName;
}
package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Entity representing a Work Order in the system.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "work_order", schema = "production")
public class WorkOrder extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "work_order_id", nullable = false)
    private Long workOrderId;

    @NotBlank(message = "{error.workOrder.request.name.empty}")
    @Column(name = "work_order_name", length = 255, nullable = false)
    private String workOrderName;

    @NotNull(message = "{error.workOrder.request.facilityId.empty}")
    @Column(name = "facility_id", nullable = false)
    private Long facilityId;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @NotNull(message = "{error.workOrder.request.internalOrganizationId.empty}")
    @Column(name = "internal_organization_id", nullable = false)
    private Long internalOrganizationId;

    @Column(name = "produce_quantity", precision = 19, scale = 4)
    private BigDecimal producedQuantity;

    @Column(name = "uom_id")
    private Long uomId;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "panel_id")
    private Long panelId;

    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "owner_id")
    private Long ownerId;

    @Column(name = "fix_asset_id")
    private Long fixAssetId;

    @Column(name = "work_order_config_id")
    private Long workOrderConfigId;

    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "container_id")
    private Long containerId;

    @Column(name = "file_no", length = 255)
    private String fileNo;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "enquiry_id")
    private Long enquiryId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "start_date")
    private Date startDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "end_date")
    private Date endDate;

    @Column(name = "shift", length = 100)
    private String shift;

    @Column(name = "production_planning_id")
    private Long productionPlanningId;

    @Column(name = "is_manual")
    private Boolean isManual;

    @Column(name = "is_attached_order")
    private Boolean isAttachedOrder;
}

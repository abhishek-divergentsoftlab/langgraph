package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "production_planning", schema = "sales")
public class ProductionPlanning extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "production_planning_id")
    private Long productionPlanningId;

    @NotNull(message = "{error.productionPlanning.request.fileId.empty}")
    @Column(name = "file_id")
    private Long fileId;

    @NotNull(message = "{error.productionPlanning.request.customerId.empty}")
    @Column(name = "customer_id")
    private Long customerId;

    @NotNull(message = "{error.productionPlanning.request.date.empty}")
    @Temporal(TemporalType.DATE)
    @Column(name = "date")
    private Date date;

    @Column(name = "status", length = 50)
    private String status;

    @NotNull(message = "{error.productionPlanning.request.containerId.empty}")
    @Column(name = "container_id")
    private Long containerId;

    @NotNull(message = "{error.productionPlanning.request.orderId.empty}")
    @Column(name = "order_id")
    private Long orderId;

    @NotNull(message = "{error.productionPlanning.request.quantity.empty}")
    @Positive(message = "{error.productionPlanning.request.quantity.positive}")
    @Column(name = "quantity")
    private Long quantity;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "container_planning_order", schema = "sales")
@Getter
@Setter
public class ContainerPlanningOrder extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "container_planning_order_id", nullable = false, unique = true)
    private Long containerPlanningOrderId;

    @Column(name = "container_id", nullable = false)
    private Long containerId;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "quantity", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantity;

    @Column(name = "from_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fromDate;

    @Column(name = "thru_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date thruDate;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
}

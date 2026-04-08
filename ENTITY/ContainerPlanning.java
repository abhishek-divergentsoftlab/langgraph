package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "container_planning", schema = "sales")
@Getter
@Setter
public class ContainerPlanning extends Auditable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "container_id", nullable = false, unique = true)
    private Long containerId;

    @Column(name = "container_type_id", nullable = false)
    private Long containerTypeId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;
    
    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "description")
    private String description;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "delivery_date")
    @Temporal(TemporalType.DATE)
    private Date deliveryDate;

    @Column(name = "internal_organization_id")
    private Long internalOrgId;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "file_number")
    private String fileNumber;

    @Column(name = "container_number")
    private String containerNumber;

    @Column(name = "thru_date")
    @Temporal(TemporalType.DATE)
    private Date thruDate;

    @Column(name = "from_date")
    @Temporal(TemporalType.DATE)
    private Date fromDate;

    @Column(name = "dispatch_date")
    @Temporal(TemporalType.DATE)
    private Date dispatchDate;

    @Column(name = "priority", nullable = false)
    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Column(name = "net_weight")
    private BigDecimal netWeight;

    @Column(name = "gross_weight")
    private BigDecimal grossWeight;

    @Column(name = "quantity")
    private BigDecimal quantity;

    @Column(name = "actual_dispatch_date")
    @Temporal(TemporalType.DATE)
    private Date actualDispatchDate;

    @Transient
    private List<ContainerPlanningOrder> containerPlanningOrders;
    
    @Transient
    private Panel panel;
    
    @Column(name = "panel_id", nullable = false)
    private Long panelId;
    
    @Transient
    private String panelName;

    @Transient
    private String customerName;

    @Transient
    private String productName;

    @Transient
    private String ownerName;
    
    @Transient
    private String internalOrgName;
    
    @Transient
    private String containerTypeName;
    
    @Transient
    private String createdByName;
    
    @Transient
    private String lastModifiedByName;
    
    public enum Priority {
        LOW, MEDIUM, HIGH
    }
}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "sales_order_header_uom_details", schema = "sales")
@Getter
@Setter
@NoArgsConstructor
public class SalesOrderHeaderUomDetails extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sales_order_header_uom_details_id")
    private Long salesOrderHeaderUomDetailsId;
    @Column(name = "order_id", nullable = false)
    private Long orderId;
    @Column(name = "panel_default_uom_id", nullable = false)
    private Long panelDefaultUomId;
    @Column(name = "default_uom_id", nullable = false, length = 500)
    private Long defaultUomId;
    @Column(name = "panel_converter_id", nullable = true)
    private Long panelConverterId;
    @Column(name = "converter_uom_id", nullable = true)
    private Long converterUomId;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Transient
    private String panelDefaultUomName;

    @Transient
    private String converterUomName;

    @Transient
    private String defaultUomName;
}

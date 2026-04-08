package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
@Entity
@Table(name = "panel_summery_field_configuration", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelSummeryFieldConfiguration extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_summery_field_configuration_id", nullable = false)
    private Long panelSummeryFieldConfigurationId;

    @Column(name = "organization_id" , nullable = false )
    private Long organizationId;

    @Column(name = "description")
    private String description;

    @Column(name = "summary_component_name")
    private String summaryComponentName;

    @Column(name = "header_name")
    private String headerName;

    @Column(name = "aggregation_function")
    private String aggregationFunction;

    @Column(name = "aggregation_label")
    private String aggregationLabel;

    @Column(name = "is_aggregation_field")
    private Boolean isAggregationField;

    @Column(name = "serial_no")
    private Integer serialNo;

    @Column(name = "panel_id" , nullable = false)
    private Long panelId;
    @Column(name = "component_id")
    private Long componentId;

    @Column(name = "panel_component_id")
    private Long panelComponentId;

    @Column(name = "component_field_id")
    private Long componentFieldId;

    @Column(name = "field_id")
    private Long fieldId;

    @Column(name = "panel_configuration_id")
    private Long panelConfigurationId;

    @Column(name = "component_serial_no")
    private Long componentSerialNo;

    @Column(name = "else_value")
    private String elseValue;
}

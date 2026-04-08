package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dynamic_report_filter_config", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class DynamicReportFilterConfig extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dynamic_report_filter_config_id", nullable = false)
    private Long dynamicReportFilterConfigId;

    @NotBlank(message = "Dynamic Report Filter Config Name must not be blank")
    @Size(max = 255, message = "Filter Config Name must not exceed 255 characters")
    @Column(name = "dynamic_report_filter_config_name", nullable = false, length = 255)
    private String dynamicReportFilterConfigName;

    @NotNull(message = "Dynamic Report Config ID must not be null")
    @Column(name = "dynamic_report_config_id", nullable = false)
    private Long dynamicReportConfigId;

    @Column(name = "organization_id")
    private Long organizationId;

    @NotNull(message = "Serial number must not be null")
    @Column(name = "serial_no")
    private Integer serialNo;

    @NotBlank(message = "Label must not be blank")
    @Column(name = "label")
    private String label;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Column(name = "description")
    private String description;

    @NotBlank(message = "Field type must not be blank")
    @Column(name = "field_type")
    private String fieldType;

    @NotBlank(message = "Field name must not be blank")
    @Column(name = "field_name")
    private String fieldName;

    @Column(name = "field_value", columnDefinition = "LONGTEXT")
    private String fieldValue;

    @Column(name = "is_required")
    private Boolean isRequired = false;

    @Column(name = "min_value")
    private String minValue;

    @Column(name = "max_value")
    private String maxValue;

    @NotBlank(message = "DB Column Name must not be blank")
    @Column(name = "db_column_name")
    private String dbColumnName;

    @Column(name = "db_table_alias")
    private String dbTableAlias;
    
    @Transient
    private String dynamicReportConfigName;
}

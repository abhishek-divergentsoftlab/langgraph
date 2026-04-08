package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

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
@Table(name = "dynamic_report_config", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class DynamicReportConfig extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dynamic_report_config_id", nullable = false)
    private Long dynamicReportConfigId;

    @NotBlank(message = "Dynamic Report Config Name must not be blank")
    @Size(max = 255, message = "Dynamic Report Config Name must not exceed 255 characters")
    @Column(name = "dynamic_report_config_name", nullable = false, length = 255)
    private String dynamicReportConfigName;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    @Column(name = "description")
    private String description;

    @NotNull(message = "Serial number must not be null")
    @Column(name = "serial_number")
    private Integer serialNumber;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "status")
    private String status;

    @NotBlank(message = "SQL query must not be blank")
    @Column(name = "sql_query", columnDefinition = "LONGTEXT")
    private String sqlQuery;

    @NotBlank(message = "Module name must not be blank")
    @Column(name = "module_name")
    private String moduleName;

    @Column(name = "select_projection_query")
    private String selectProjectionQuery;

    @Column(name = "from_clause_query")
    private String fromClauseQuery;

    @Column(name = "where_clause_query")
    private String whereClauseQuery;

    @Column(name = "projection_name")
    private String projectionName;
    
    @Transient
    private List<DynamicReportFilterConfig> dynamicReportFilterConfigs;

    @Transient
    private String createdByName;
    
    @Transient
    private List<Map<String,Object>> queryResult;    
}

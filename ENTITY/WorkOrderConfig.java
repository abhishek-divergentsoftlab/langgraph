package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "work_order_config", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class WorkOrderConfig extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "work_order_config_id")
    private Long workOrderConfigId;

    @NotBlank(message = "{error.workOrderConfig.request.name.empty}")
    @Column(name = "work_order_config_name", length = 255)
    private String workOrderConfigName;

    @NotBlank(message = "{error.workOrderConfig.request.description.empty}")
    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "status", length = 50)
    private String status;

    @NotNull(message = "{error.workOrderConfig.request.serialNo.empty}")
    @Column(name = "serial_no")
    private Integer serialNo;

    @NotNull(message = "{error.workOrderConfig.request.panelId.empty}")
    @Column(name = "panel_id")
    private Long panelId;

    @NotNull(message = "{error.workOrderConfig.request.departmentId.empty}")
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "work_order_key", length = 255)
    private String workOrderConfigKey;

    @Column(name = "is_live")
    private Boolean isLive;

    @Column(name = "organization_id")
    private Long organizationId;

    @Transient
    private String panelName;

    @Transient
    private String departmentName;
}

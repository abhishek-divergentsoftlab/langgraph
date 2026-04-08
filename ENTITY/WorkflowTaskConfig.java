package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow_task_config", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class WorkflowTaskConfig extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workflow_task_config_id")
    private Long workflowTaskConfigId;

    @Column(name = "workflow_config_id")
    private Long workflowConfigId;

    @NotBlank(message = "BPMN Task Key must not be blank")
    @Size(max = 255, message = "BPMN Task Key must be at most 255 characters")
    @Column(name = "bpmn_task_key")
    private String bpmnTaskKey;

    @Column(name = "task_config_key")
    private String taskConfigKey;

    @Size(max = 50, message = "Assign Type must be at most 50 characters")
    @Column(name = "assign_type")
    private String assignType;

    @NotNull(message = "Is Single Assignee must not be null")
    @Column(name = "is_single_assignee")
    private Boolean isSingleAssignee = false;

    @NotNull(message = "Is Default Routing must not be null")
    @Column(name = "is_default_routing")
    private Boolean isDefaultRouting = false;

    @Size(max = 500, message = "Routing URL must be at most 500 characters")
    @Column(name = "routing_url")
    private String routingUrl;

    @Size(max = 255, message = "Assign Priority Algorithm must be at most 255 characters")
    @Column(name = "assign_priority_algorithm")
    private String assignPriorityAlgorithm;

    @Size(max = 100, message = "Button Label must be at most 100 characters")
    @Column(name = "button_label")
    private String buttonLabel;

    @Size(max = 100, message = "Button Class must be at most 100 characters")
    @Column(name = "button_class")
    private String buttonClass;

    @Size(max = 100, message = "Button Icon must be at most 100 characters")
    @Column(name = "button_icon")
    private String buttonIcon;

    @Size(max = 255, message = "Button Tooltip Description must be at most 255 characters")
    @Column(name = "button_tooltip_desc")
    private String buttonTooltipDesc;

    @Column(name = "version")
    private String version ;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "component_id")
    private Long componentId;

    @Column(name = "due_date_type")
    private String dueDateType;

    @Column(name = "due_date_value")
    private String dueDateValue;

    private String description;
    @Transient
    private String componentName;

    @Transient
    private List<WorkflowTaskAssignee> workflowTaskAssignees;

}

package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow_config", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class WorkflowConfig extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workflow_config_id")
    private Long workflowConfigId;

    @NotBlank(message = "Workflow Config Name must not be blank")
    @Size(max = 255, message = "Workflow Config Name must be at most 255 characters")
    @Column(name = "workflow_config_name")
    private String workflowConfigName;

    @Size(max = 500, message = "Description must be at most 500 characters")
    @Column(name = "description")
    private String description;

    @Column(name = "workflow_config_key")
    private String workflowConfigKey;

    @Column(name = "document_type")
    private String documentType;

    @Column(name = "version")
    private String version = "V1";

    @Column(name = "bpmn_file")
    private String bpmnFile;

    @Column(name = "file_path")
    private String filePath;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "actual_file_name")
    private String actualFileName;

    @NotBlank(message = "BPN Process Definition Key is required")
    @Column(name="bpn_process_definition_key")
    private String bpnProcessDefinitionKey;

    private String status;

    @Transient
    private List<WorkflowTaskConfig> workflowTaskConfigs;

    @Transient
    private Boolean mapped;
    @Transient
    private Long panelWorkflowConfigId;

}

package com.divergentsl.fibc.crm.entity;

import com.divergentsl.fibc.crm.workflow.model.ProcessWF;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "workflow", schema = "wf")
@Getter
@Setter
@NoArgsConstructor
public class Workflow extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "workflow_id")
	private Long workflowId;

	@Column(name = "workflow_config_id", nullable = true)
	private Long workflowConfigId;

	@Column(name = "workflow_start_datetime", nullable = false)
	private LocalDateTime workflowStartDatetime;

	@Column(name = "workflow_end_datetime")
	private LocalDateTime workflowEndDatetime;

	@Column(name = "workflow_key", nullable = false, length = 255)
	private String workflowKey;

	@Column(name = "workflow_bussiness_key", nullable = false, length = 255)
	private String workflowBussinessKey;

	@NotNull(message = "error.document.id.not.found")
	@Column(name = "document_id", nullable = false)
	private Long documentId;

	@NotBlank(message = "error.current.status.not.found")
	@Column(name = "current_status", nullable = false, length = 255)
	private String currentStatus;

	@NotBlank(message = "error.document.type.not.found")
	@Column(name = "document_type", nullable = false, length = 55)
	private String documentType;

	@Column(name = "version", nullable = false, length = 255)
	private String version;

	@Column(name = "organization_id")
	private Long organizationId;
	private Integer cycle;
	private String comment;
	@Transient
	private Long ownerId;

	@Transient
	private WorkflowConfig workflowConfig;
	@Transient
	private List<ProcessWF> processList;
	@Transient
	private Long formId;
	@Transient
	private String formType;
	@Transient
	private String documentEntityOrgId;
}

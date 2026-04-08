package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow_detail", schema = "wf")
@Getter
@Setter
@NoArgsConstructor
public class WorkflowDetail extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "workflow_detail_id")
	private Long workflowDetailId;

	@Column(name = "workflow_id", nullable = false)
	private Long workflowId;

	@Column(name = "workflow_detail_key", nullable = false, length = 255)
	private String workflowDetailKey;

	@Column(name = "document_id", nullable = false)
	private Long documentId;

	@Column(name = "document_type", nullable = false, length = 55)
	private String documentType;

	@Column(name = "workflow_task_config_id", nullable = false)
	private Long workflowTaskConfigId;

	@Column(name = "workflow_config_id", nullable = false)
	private Long workflowConfigId;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "panel_id", nullable = false)
	private Long panelId;

	@Column(name = "component_id", nullable = false)
	private Long componentId;

	@Column(name = "version", nullable = false, length = 255)
	private String version;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "bpmn_process_complete_task_id")
	private String bpmnProcessCompleteTaskId;

}

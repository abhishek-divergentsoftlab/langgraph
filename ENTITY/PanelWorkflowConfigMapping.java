package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "panel_workflow_config_mapping", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class PanelWorkflowConfigMapping extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "panel_workflow_config_id")
	private Long panelWorkflowConfigId;

	@Column(name = "description", length = 500, nullable = false)
	private String description;

	@Column(name = "version", length = 55)
	private String version;

	@Column(name = "panel_workflow_config_key", length = 255, nullable = false)
	private String panelWorkflowConfigKey;

	@Column(name = "panel_id", nullable = false)
	private Long panelId;

	@Column(name = "workflow_config_id", nullable = false)
	private Long workflowConfigId;

	@Column(name = "auto_send_for_approval", nullable = false)
	private Boolean autoSendForApproval;

	@Column(name = "execute_serial_no", nullable = false)
	private Integer executeSerialNo;

	@Column(name = "organization_id")
	private Long organizationId;

	@Transient
	private String panelName;

	@Transient
	private String workflowConfigName;

}

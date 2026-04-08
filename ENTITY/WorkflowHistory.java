package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "workflow_history", schema = "wf")
@Getter
@Setter
@NoArgsConstructor
public class WorkflowHistory extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "workflow_history_id")
	private Long workflowHistoryId;

	@Column(name = "workflow_id", nullable = false)
	private Long workflowId;

	@Column(name = "current_status", length = 255)
	private String currentStatus;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "action_date", nullable = false)
	private LocalDateTime actionDate;

	@Column(name = "organization_id")
	private Long organizationId;

}

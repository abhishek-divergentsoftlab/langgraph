package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "workflow_task_assignee", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class WorkflowTaskAssignee extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workflow_task_assignee_id")
    private Long workflowTaskAssigneeId;

    @Column(name = "workflow_task_config_id")
    private Long workflowTaskConfigId;

    @NotBlank(message = "Assign Type must not be blank")
    @Size(max = 50, message = "Assign Type must be at most 50 characters")
    @Column(name = "assign_type")
    private String assignType;

    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "is_initiator")
    private Boolean initiator;

}

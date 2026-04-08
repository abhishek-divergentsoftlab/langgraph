package com.divergentsl.fibc.crm.entity;

import java.time.LocalDateTime;

import com.divergentsl.fibc.crm.enums.ActionType;
import com.divergentsl.fibc.crm.enums.Stage;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "component_field_visibility_restriction", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentFieldVisibilityRestriction extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_field_visibility_restriction_id")
	private Long componentFieldVisibilityRestrictionId;

	@Column(name = "component_field_id", nullable = false)
	private Long componentFieldId;

	@Enumerated(EnumType.STRING)
	@Column(name = "action_type", nullable = false, length = 50)
	private ActionType actionType;

	@Enumerated(EnumType.STRING)
	@Column(name = "stage", length = 50)
	private Stage stage;

	@Column(name = "from_date")
	private LocalDateTime fromDate;

	@Column(name = "thru_date")
	private LocalDateTime thruDate;

	@Column(name = "component_id", nullable = false)
	private Long componentId;

	@Column(name = "restricted_role_id", nullable = false)
	private Long restrictedRoleId;
	
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	
	@Transient
	private String componentName;

	@Transient
	private String componentFieldName;

	@Transient
	private String restrictedRoleName;
	
	@Transient
	private String createdByName;

	@Transient
	private String lastModifiedByName;
}

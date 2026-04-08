package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "component_field_validation", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentFieldValidation extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_field_validation_id")
	private Long componentFieldValidationId;

	@Column(name = "component_field_id")
	private Long componentFieldId;

	@Column(name = "validation_type")
	private String validationType;

	@Column(name = "function")
	private String function;

	@Column(name = "message_key")
	private String messageKey;

	@Column(name = "organization_id")
	private Long organizationId;
	
	@Transient
	private String componentFieldDescription;
	
	@Transient
	private Function functionObj;

	public ComponentFieldValidation(Long componentFieldValidationId,
									Long componentFieldId,
									String validationType,
									String function,
									String messageKey,
									Long organizationId) {
		super();
		this.componentFieldValidationId = componentFieldValidationId;
		this.componentFieldId = componentFieldId;
		this.validationType = validationType;
		this.function = function;
		this.messageKey = messageKey;
		this.organizationId = organizationId;
	}

}

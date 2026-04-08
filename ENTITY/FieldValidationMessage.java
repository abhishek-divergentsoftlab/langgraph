package com.divergentsl.fibc.crm.entity;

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
@Table(name = "field_validation_message", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class FieldValidationMessage extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "field_validation_message_id")
	private Long fieldValidationMessageId;

	@Column(name = "field_validation_message_key")
	private String fieldValidationMessageKey;

	@Column(name = "message_key")
	private String messageKey;

	@Column(name = "language")
	private String language;

	@Column(name = "value")
	private String value;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "component_field_id")
	private Long componentFieldId;
	
	@Transient
	private String componentFieldDescription;

	public FieldValidationMessage(Long fieldValidationMessageId,
								  String fieldValidationMessageKey,
								  String messageKey,
								  String language,
								  String value,
								  Long organizationId,
								  Long componentFieldId) {
		super();
		this.fieldValidationMessageId = fieldValidationMessageId;
		this.fieldValidationMessageKey = fieldValidationMessageKey;
		this.messageKey = messageKey;
		this.language = language;
		this.value = value;
		this.organizationId = organizationId;
		this.componentFieldId = componentFieldId;
	}


}

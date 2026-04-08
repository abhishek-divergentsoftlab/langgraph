package com.divergentsl.fibc.crm.entity;

import com.divergentsl.fibc.crm.enums.CommonType;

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
@Table(name = "component_field_format", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentFieldFormat extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_field_format_id")
	private Long componentFieldFormatId;

	@Column(name = "format_type")
	private CommonType formatType;

	@Column(name = "format", length = 255)
	private String format;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "component_field_id")
	private Long componentFieldId;
	
	@Transient
	private String componentFieldDescription;
	
	@Transient
	private Function function;

	public ComponentFieldFormat(Long componentFieldFormatId,
								CommonType formatType,
								String format,
								Long organizationId,
								Long componentFieldId) {
		super();
		this.componentFieldFormatId = componentFieldFormatId;
		this.formatType = formatType;
		this.format = format;
		this.organizationId = organizationId;
		this.componentFieldId = componentFieldId;
	}


}

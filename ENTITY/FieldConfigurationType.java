
package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "field_configuration_type", schema = "master")
@Setter
@Getter
@NoArgsConstructor
public class FieldConfigurationType extends Auditable implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "field_configuration_type_id", nullable = false)
	private Long fieldConfigurationTypeId;

	@Column(name = "field_configuration_type_key", nullable = false)
	private String fieldConfigurationTypeKey;

	@Column(name = "type_name", nullable = false)
	private String typeName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

}

package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Table(name = "organization_configuration_type", schema = "master")
@Getter
@Setter
public class OrganizationConfigurationType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "organization_configuration_type_id", nullable = false)
	private Long organizationConfigurationTypeId;

	@Column(name = "configuration_type_key")
	private String configurationTypeKey;

	@Column(name = "configuration_type_name")
	private String configurationTypeName;

	@Column(name = "description")
	private String description;
}

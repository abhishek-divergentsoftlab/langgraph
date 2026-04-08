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
@Table(name = "organization_configuration", schema = "auth")
@Getter
@Setter
public class OrganizationConfiguration extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "organization_configuration_id", nullable = false)
	private Long organizationConfigurationId;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "organization_configuration_type_id")
	private Long organizationConfigurationTypeId;

	@Column(name = "organization_configuration_key")
	private String organizationConfigurationKey;

	@Column(name = "value")
	private String value;

}

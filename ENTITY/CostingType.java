package com.divergentsl.fibc.crm.entity;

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
@Table(name = "costing_type", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class CostingType extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "costing_type_id")
	private Long costingTypeId;

	@Column(name = "costing_type_key", length = 255)
	private String costingTypeKey;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "costing_type_name", length = 255)
	private String costingTypeName;

	@Column(name = "description", length = 500)
	private String description;

}

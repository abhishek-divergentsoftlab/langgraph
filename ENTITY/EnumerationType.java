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
@Getter
@Setter
@NoArgsConstructor
@Table(name = "enumeration_type", schema = "common")
public class EnumerationType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "enumeration_type_id")
	private Long enumerationTypeId;

	@Column(name = "enumeration_type_name", length = 255, nullable = false)
	private String enumerationTypeName;

	@Column(name = "description", length = 500, nullable = false)
	private String description;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "enumeration_type_key", length = 255, nullable = false)
	private String enumerationTypeKey;

}

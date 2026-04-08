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
@Getter
@Setter
@NoArgsConstructor
@Table(name = "enumeration", schema = "common")
public class Enumeration extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "enumeration_id")
	private Long enumerationId;

	@Column(name = "enumeration_name", length = 255, nullable = false)
	private String enumerationName;

	@Column(name = "description", length = 500, nullable = false)
	private String description;

	@Column(name = "enumeration_key", length = 255, nullable = false)
	private String enumerationKey;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "enumeration_type_id")
	private Long enumerationTypeId;

	@Transient
	private String typeName;

	@Transient
	private String organizationName;

}

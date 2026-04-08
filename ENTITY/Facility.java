package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "facility", schema = "inv")
@Entity
public class Facility extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "facility_id", nullable = false)
	private Long facilityId;

	@Column(name = "facility_name")
	private String facilityName;

	@Column(name = "facility_type")
	private String facilityType;

	@Column(name = "description")
	private String description;

	@Column(name = "owner_id")
	private Long ownerId;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "internal_organization_id")
	private Long internalOrganizationId;

	@Column(name = "status", length = 255, nullable = false)
	private String status;

	@Transient
	private String ownerName;

	@Transient
	private String internalOrganizationName;
}

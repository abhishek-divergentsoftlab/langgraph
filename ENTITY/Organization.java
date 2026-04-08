package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@Table(name = "organization", schema = "auth")
@Getter
@Setter
public class Organization extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "organization_name")
	private String organizationName;

	@Column(name = "organization_short_name")
	private String organizationShortName;

	@Column(name = "description")
	private String description;

	@Column(name = "domain")
	private String domain;

	@Column(name = "website")
	private String website;

	@Column(name = "logo_url")
	private String logoUrl;

	@Column(name = "registration_date")
	private LocalDateTime registrationDate;

	@Column(name = "registration_expire_date")
	private LocalDateTime registrationExpireDate;
	
	@Column(name = "agree_terms")
	private Boolean agreeTerms; 

	@Transient
	private List<OrganizationConfiguration> organizationConfiguration;
}

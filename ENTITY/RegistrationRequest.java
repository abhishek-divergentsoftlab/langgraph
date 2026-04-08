package com.divergentsl.fibc.crm.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "registration_request", schema = "app")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "registration_request_id")
	private Long registrationRequestId;

	@Column(name = "email", nullable = false)
	@NotNull
	private String email;

	@Column(name = "password", nullable = false)
	@NotNull
	private String password;

	@Column(name = "organization_name", nullable = false)
	@NotNull
	private String organizationName;

	@Column(name = "website")
	private String website;

	@Column(name = "prefix")
	private String prefix;

	@Column(name = "first_name", nullable = false)
	@NotNull
	private String firstName;

	@Column(name = "middle_name")
	private String middleName;

	@Column(name = "last_name", nullable = false)
	@NotNull
	private String lastName;

	@Column(name = "contact_no", nullable = false)
	@NotNull
	private String contactNo;

	@Column(name = "status")
	private String status;

	@Column(name = "action_taken_date")
	private LocalDateTime actionTakenDate;

	@Column(name = "action_taken_by")
	private Long actionTakenBy;

	@Column(name = "remark")
	private String remark;

	@Column(name = "request_tracking_id")
	private UUID requestTrackingId;

	@Column(name = "type")
	private String type;

	@Column(name = "confirm_password" )
	private String confirmPassword;
	
	@Builder.Default
	@Column(name = "agree_terms" )
	private Boolean agreeTerms=true;

	@Transient
	private String actionTakenByName;

}

package com.divergentsl.fibc.crm.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "party", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
	public class Party extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "party_id")

	private Long partyId;

	@Column(name = "party_key")

	private String partyKey;

	@Column(name = "organization_id")
	private Long organizationId;

	@NotNull(message = "{error.party.party.type.id.not.found}")
	@Column(name = "party_type_id")
	private Long partyTypeId;

	@Column(name = "prefix")
	private String prefix;

	@Column(name = "first_name")
	private String firstName;

	@Column(name = "middle_name")
	private String middleName;

	@Column(name = "last_name")
	private String lastName;

	@NotNull(message = "{error.party.joiningdate.empty}")
	@Column(name = "joining_date")
	private LocalDateTime joiningDate;

	@Column(name = "status_id")
	private String statusId;

	@Column(name = "designation")
	private String designation;
	
	@Column(name = "company_name")
	private String companyName;

	@Column(name = "company_short_name")
	private String companyShortName;
	
	@Column(name = "number_of_employee")
	private Integer numberOfEmployee;

	@Column(name = "office_site_name", length = 100)
	private String officeSiteName;

	@Column(name = "currency")
	private Long currency;

	@Column(name = "company_logo_name", length = 255)
	private String companyLogoName;

	@Column(name = "gst_in_no", length = 20)
	private String gstInNo;

	@Column(name = "cin_no", length = 21)
	private String cinNo;

	@Column(name = "ecc_no", length = 50)
	private String eccNo;

	@Column(name = "iec_no", length = 50)
	private String iecNo;
	
	@Column(name = "fax_no", length = 50)
	private String faxNo;

	@Column(name = "primary_address", length = 500)
	private String primaryAddress;

	@Column(name = "primary_phone_no", length = 20)
	private String primaryPhoneNo;

	@Column(name = "primary_email", length = 100)
	private String primaryEmail;

	@Column(name = "file_path", length = 255)
	private String filePath;
	
	@Column(name = "department_id")
	private Long departmentId;
	
	@Column(name = "internal_organization_id")
	private Long internalOrgnizationId;
	
	@Column(name = "facility_id")
	private Long facilityId;
	
	@Column(name = "source")
	private String source;
	
	@Transient
	private String addressLine1;

	@Transient
	private String addressLine2;

	@Transient
	private String city;

	@Transient
	private String state;

	@Transient
	private String pinCode;

	@Transient
	private String country;

	@Transient
	private String countryCode;
	
	@Transient
	private String fullName;

}

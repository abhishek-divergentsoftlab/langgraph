package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "party_contact", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
public class PartyContact extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "party_contact_id")
	private Long partyContactId;

	@Column(name = "contact_key")
	private String contactKey;

	@Column(name = "party_contact_type_id")
	private Long partyContactTypeId;

	@Column(name = "address_line1")
	private String addressLine1;

	@Column(name = "address_line2")
	private String addressLine2;

	@Column(name = "country")
	private String country;

	@Column(name = "state")
	private String state;

	@Column(name = "city")
	private String city;

	@Column(name = "country_code")
	private String countryCode;

	@Column(name = "contact_no")
	private String contactNo;

	@Column(name = "pin_code")
	private String pinCode;

	@Column(name = "email")
	private String email;

	@Column(name = "fax_no")
	private String faxNo;

	@Column(name = "party_id")
	private Long partyId;

	@Column(name = "organization_id")
	private Long organizationId;
	@Column(name = "other")
	private String other;
	
	@Column(name = "is_primary_contact", nullable = false)
	private boolean isPrimaryContact = false;

}

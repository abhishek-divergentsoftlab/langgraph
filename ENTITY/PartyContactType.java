package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "party_contact_type", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class PartyContactType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "party_contact_type_id")
	private Long partyContactTypeId;

	@Column(name = "contact_type_key")
	private String contactTypeKey;

	@Column(name = "contact_type_name")
	private String contactTypeName;

	@Column(name = "description")
	private String description;

}

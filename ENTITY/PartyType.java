package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "party_type", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class PartyType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "party_type_id")
	private Long partyTypeId;

	@Column(name = "type_key")
	private String typeKey;

	@Column(name = "party_type_name")
	private String partyTypeName;

	@Column(name = "description")
	private String description;

}

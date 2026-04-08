package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "uom", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class Uom extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "uom_id", nullable = false)
	private Long uomId;

	@Column(name = "uom_key", nullable = false,unique = true)
	private String uomKey;

	@Column(name = "uom_name", nullable = false)
	private String uomName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "short_name", nullable = false)
	private String shortName;
	
	@Column(name = "uom_type_id", nullable = false)
	private Long uomTypeId;

	public Uom(Long uomId, String uomKey, String uomName, String description, String shortName, Long uomTypeId) {
		super();
		this.uomId = uomId;
		this.uomKey = uomKey;
		this.uomName = uomName;
		this.description = description;
		this.shortName = shortName;
		this.uomTypeId = uomTypeId;
	}

}

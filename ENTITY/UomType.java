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
@Table(name = "uom_type", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class UomType extends Auditable implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "uom_type_id", nullable = false)
	private Long uomTypeId;

	@Column(name = "type_name", nullable = false)
	private String typeName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "short_name", nullable = false)
	private String shortName;

	@Column(name = "type_key", nullable = false, unique = true)
	private String typeKey;

	public UomType(Long uomTypeId, String typeName, String description, String shortName, String typeKey) {
		super();
		this.uomTypeId = uomTypeId;
		this.typeName = typeName;
		this.description = description;
		this.shortName = shortName;
		this.typeKey = typeKey;
	}

}

package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import com.divergentsl.fibc.crm.enums.DBColumnType;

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
@Table(name = "field_type", schema = "master")
@Setter
@Getter
@NoArgsConstructor
public class FieldTypeMaster extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "field_type_id", nullable = false)
	private Long fieldTypeId;

	@Column(name = "field_type_key", nullable = false)
	private String fieldTypeKey;

	@Column(name = "field_type", nullable = false)
	private String fieldType;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "uom_id")
	private Long uomId;
	
	@Transient
	private String uomName;
	
	@Column(name = "db_column_type")
	private DBColumnType dbColumnType = DBColumnType.VARCHAR;

	public FieldTypeMaster(Long fieldTypeId, String fieldTypeKey, String fieldType,
					 String description, Long uomId, DBColumnType dbColumnType) {
		super();
		this.fieldTypeId = fieldTypeId;
		this.fieldTypeKey = fieldTypeKey;
		this.fieldType = fieldType;
		this.description = description;
		this.uomId = uomId;
		this.dbColumnType = dbColumnType;
	}
}

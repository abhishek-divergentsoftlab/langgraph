package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import com.divergentsl.fibc.crm.enums.DBColumnType;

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
@Table(name = "field_column_mapping", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class FieldColumnMapping extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "field_column_mapping_id", nullable = false)
	private Long fieldColumnMappingId;

	@Column(name = "field_id", nullable = false)
	private Long fieldId;

	@Column(name = "column_name", nullable = false, length = 255)
	private String columnName;

	@Column(name = "component_id")
	private Long componentId;

	@Column(name = "component_field_id")
	private Long componentFieldId;

	@Column(name = "table_name", length = 255)
	private String tableName;

	@Column(name = "field_type", length = 255)
	private String fieldType;
	
	@Column(name = "db_column_type")
	private DBColumnType dbColumnType = DBColumnType.VARCHAR;

	@Column(name = "column_length")
	private Integer columnLength;

	@Column(name = "is_nullable")
	private Boolean isNullable = true;

	@Column(name = "is_default_column")
	private Boolean isDefaultColumn = false;

	@Column(name = "is_require_indexing")
	private Boolean isRequireIndexing = false;

	@Column(name = "status", length = 255, nullable = false)
	private String status;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "default_value")
	private String defaultValue;

	@Column(name = "identifier_key", nullable = false, length = 255)
	private String identifierKey;
	
	@Column(name = "component_version", nullable = false, length = 255)
	private String componentVersion;
	
	@Column(name = "component_field_version", nullable = false, length = 255)
	private String componentFieldVersion;
	
	@Column(name = "field_version", nullable = false, length = 255)
	private String fieldVersion;
	
	@Column(name = "version", nullable = false, length = 255)
	private String version;
	
}

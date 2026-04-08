package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "field", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class Field extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "field_id", nullable = false)
	private Long fieldId;
	@Column(name = "field_key", nullable = false)
	private String fieldKey;
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	@NotNull(message = "{error.field.type.id.not.found}")
	@Column(name = "field_type_id", nullable = false)
	private Long fieldTypeId;
	@NotEmpty(message = "{error.field.label.empty}")
	@Column(name = "field_label", nullable = false)
	private String fieldLabel;
	@NotEmpty(message = "{error.field.name.empty}")
	@Column(name = "field_name", nullable = false)
	private String fieldName;
	@Column(name = "place_holder", length = 500)
	private String placeHolder;
	@Column(name = "description", length = 500)
	private String description;
	@Column(name = "version", nullable = false, length = 255)
	private String version;
	@NotNull(message = "{error.uom.id.not.found}")
	@Column(name = "uom_id")
	private Long uomId;
	@Column(name = "is_live")
	private Boolean isLive = false;

	@Transient
	private String uomName;

	@Transient
	private String fieldTypeName;
	
	@Transient
	private FieldTypeMaster fieldType;
	
	@Transient
	private FieldConfiguration fieldConfiguration;
	
	@Transient
	private List<FieldConfiguration> fieldConfigurationList;
	
	@NotEmpty(message = "{error.field.dbColumnName.empty}")
	@Column(name = "db_column_name", length = 255)
	private String dbColumnName;
	
	@Column(name = "is_default")
	private Boolean isDefault = false;
	
	@Transient
    private String uuid = UUID.randomUUID().toString();

	public Field(Long fieldId, String fieldKey, Long organizationId, Long fieldTypeId, String fieldLabel,
				 String fieldName, String placeHolder, String description, String version,
				 Boolean isLive, String dbColumnName, Boolean isDefault, Long uomId) {
		super();
		this.fieldId = fieldId;
		this.fieldKey = fieldKey;
		this.organizationId = organizationId;
		this.fieldTypeId = fieldTypeId;
		this.fieldLabel = fieldLabel;
		this.fieldName = fieldName;
		this.placeHolder = placeHolder;
		this.description = description;
		this.version = version;
		this.isLive = isLive;
		this.dbColumnName = dbColumnName;
		this.isDefault = isDefault;
		this.uomId = uomId;
	}



}

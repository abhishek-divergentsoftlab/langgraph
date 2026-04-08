package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "component", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class Component extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_id")
	private Long componentId;
	@Column(name = "component_key", nullable = false)
	private String componentKey;
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	@Column(name = "description", nullable = false, length = 500)
	private String description;
	@Column(name = "component_name", nullable = false)
	private String componentName;
	@Column(name = "version", nullable = false)
	private String version;
	@Column(name = "is_live")
	private Boolean isLive = false;
	
	@Column(name = "row_grid_class")
	private String rowGridClass = "col-md-6";

	@Column(name = "status")
	private String status;
	
	@Column(name="component_type")
	private String componentType;

	@Transient
	private Integer flowNum;

	@Transient
	private List<ComponentField> componentFieldList;
	@Transient
	private Boolean mapped;
	@Transient
	private Long panelComponentComponentMappingID;
	@Transient
	private Integer serialNo;
	
	@Transient
	private List<List<ComponentField>> tabularItemValues = new ArrayList<>();
	
	@Transient
	private List<ComponentField> masterCopy;
	
	@Transient
	private Integer editIndex = -1;
	
	@Transient
	private Boolean isSubmited = false;
	
	@Transient
	private Boolean isValid = true;
	
	@Transient
	private Boolean isVisible = Boolean.TRUE;
	
	@Transient
	private List<ComponentFunctionMapping> componentFunctionMappings;
	
	@NotEmpty(message = "error.component.dbTableName.empty")
	@Column(name = "db_table_name", length = 255)
	private String dbTableName;
	
	@Transient
	private String documentDataIdentifierKey;
	
	@Transient
	private String mappingIdentifierKey;
	
	@Transient
	private Long panelId;
	
	@Transient
	private Long panelComponentId;
	
	@Transient
    private String uuid = UUID.randomUUID().toString();

	@Column(name = "diagram_3d_attribute_key", length = 255)
	private String diagram3dAttributeKey;

	public Component(Long componentId,
					 String componentKey,
					 Long organizationId,
					 String description,
					 String componentName,
					 String version,
					 Boolean isLive,
					 String rowGridClass,
					 String status,
					 String componentType,
					 String dbTableName,
					 String diagram3dAttributeKey) {
		super();
		this.componentId = componentId;
		this.componentKey = componentKey;
		this.organizationId = organizationId;
		this.description = description;
		this.componentName = componentName;
		this.version = version;
		this.isLive = isLive;
		this.rowGridClass = rowGridClass;
		this.status = status;
		this.componentType = componentType;
		this.dbTableName = dbTableName;
		this.diagram3dAttributeKey = diagram3dAttributeKey;
	}

}

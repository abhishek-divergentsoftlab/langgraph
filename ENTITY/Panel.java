package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "panel", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class Panel extends Auditable implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "panel_id")
	private Long panelId;
	@Column(name = "panel_key", nullable = false)
	private String panelKey;
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	@Column(name = "panel_name", nullable = false)
	@NotEmpty(message = "{error.panel.name.empty}")
	private String panelName;
	@Column(name = "description", nullable = false, length = 500)
	private String description;
	@Column(name = "version")
	private String version;
	@Column(name = "owner_id")
	private Long ownerId;
	private String status;
	@Column(name = "is_live")
	private Boolean isLive = false;
	@Column(name = "panel_type")
	private String panelType;
	@Transient
	private Integer flowNum;
	@Transient
	private String ownerName;
	@Transient
	private List<PanelComponent> panelComponentList;
	
	@Transient
	private List<PanelSummeryConfiguration> panelSummeryConfigurations;
	
	@Transient
	private List<PanelReportMapping> panelReportMappings;
	
	@Transient
	private List<PanelRuleMapping> panelRuleMappings;
	
	@Transient
	private List<PanelUom> panelUoms;
	
	@Transient
	private List<PanelDefaultUom> panelDefaultUoms;
	
	@Transient
	private List<PanelPlanningConfiguration> panelPlanningConfigurations;

	@Column(name = "view_type", columnDefinition = "varchar(255) default 'TAB'")
	private String viewType;

	@Column(name = "diagram_3d_attribute_key", length = 255)
	private String diagram3dAttributeKey;
}

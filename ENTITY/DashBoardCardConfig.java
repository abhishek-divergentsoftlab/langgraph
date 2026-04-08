package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.UUID;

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
@Table(name = "dashboard_card_config", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class DashBoardCardConfig extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "dashboard_card_config_id")
	private Long dashBoardCardConfigId;

	@Column(name = "dashboard_card_config_name", nullable = false)
	private String dashBoardCardConfigName;

	@Column(name = "description")
	private String description;

	@Column(name = "column_grid")
	private String columnGrid;

	@Column(name = "dashboard_card_config_key")
	private String dashBoardCardConfigKey;

	@Column(name = "view_type")
	private String viewType;

	@Column(name = "label")
	private String label;

	@Column(name = "icon_class")
	private String iconClass;

	@Column(name = "status")
	private String status;

	@Column(name = "sql_query", columnDefinition = "TEXT")
	private String sqlQuery;

	@Column(name = "dashboard_config_id")
	private Long dashBoardConfigId;

	@Column(name = "version", length = 50)
	private String version;
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "serial_no")
	private Integer serialNo;

   @Transient
   private List<CardConfigDataMapping>cardConfigDataMappingList;
	@Transient
	private List<Map<String,Object>>data;
	
	@Transient
    private String uuid = UUID.randomUUID().toString();
	
}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "card_config_data_mapping", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class CardConfigDataMapping extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "card_Config_data_mapping_id", nullable = false)
	private Long cardConfigDataMappingId;

	@Column(name = "card_config_id", nullable = false)
	private Long dashBoardCardConfigId;

	@Column(name = "card_config_data_mapping_key")
	private String cardConfigDataMappingKey;

	@Column(name = "serial_no")
	private Integer serialNo;

	@Column(name = "label")
	private String label;

	@Column(name = "description")
	private String description;

	@Column(name = "field_name")
	private String fieldName;

	@Column(name = "db_column_name")
	private String dbColumnName;

	@Column(name = "version")
	private String version;
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	@Transient
	private String dashBoardCardConfigName;}

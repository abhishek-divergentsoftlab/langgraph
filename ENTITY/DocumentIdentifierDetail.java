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
@Table(name = "document_identifier_detail", schema = "ddl")
@Setter
@Getter
@NoArgsConstructor
public class DocumentIdentifierDetail extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "document_identifier_detail_id", nullable = false)
	private Long documentIdentifierDetailId;
	
	@Column(name = "component_id")
	private Long componentId;
	
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	
	@Column(name = "document_id", nullable = false)
	private Long documentId;
	
	@Column(name = "document_type", nullable = false, length = 255)
	private String documentType;
	
	@Column(name = "form_type", nullable = false, length = 255)
	private String formType;
	
	@Column(name = "panel_id")
	private Long panelId;
	
	@Column(name = "panel_component_id")
    private Long panelComponentId;
	
	@Column(name = "document_data_Identifier_key", nullable = false, length = 255, unique = true)
	private String documentDataIdentifierKey;
	
	@Column(name = "field_column_mapping_identifier_key", nullable = false, length = 255)
	private String fieldColumnMappingIdentifierKey;
	
	@Column(name = "serial_no")
	private Integer serialNo;

	public DocumentIdentifierDetail(Long componentId, Long documentId, String documentType, String formType,
			Long panelId, Long panelComponentId, Integer serialNo) {
		super();
		this.componentId = componentId;
		this.documentId = documentId;
		this.documentType = documentType;
		this.formType = formType;
		this.panelId = panelId;
		this.panelComponentId = panelComponentId;
		this.serialNo = serialNo;
	}	
	
}

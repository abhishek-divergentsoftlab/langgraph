package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.core.io.Resource;
import org.springframework.format.annotation.DateTimeFormat;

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
@Table(name = "file_identifier_detail", schema = "ddl")
@Setter
@Getter
@NoArgsConstructor
public class FileIdentifierDetail extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "file_identifier_detail_id", nullable = false)
	private Long fileIdentifierDetailId;
	
	@Column(name = "component_id")
	private Long componentId;
	
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	
	@Column(name = "document_id", nullable = false)
	private Long documentId;
	
	@Column(name = "document_type", nullable = false, length = 255)
	private String documentType;
	
	@Column(name = "panel_id")
	private Long panelId;
	
	@Column(name = "panel_component_id")
    private Long panelComponentId;
	
	@Column(name = "file_identifier_key", nullable = false, length = 255, unique = true)
	private String fileIdentifierKey;
	
	@Column(name = "field_column_mapping_identifier_key", length = 255)
	private String fieldColumnMappingIdentifierKey;
	
	@Column(name = "serial_no")
	private Integer serialNo;
	
	@Column(name = "actual_file_name",nullable = false)
	private String actualFileName;
	
	@Column(name = "file_name",nullable = false)
	private String fileName;
	
	@Column(name = "file_path",nullable = false)
	private String filepath;
	
	@Column(name = "from_date")
	private LocalDateTime fromDate;

	@Column(name = "thru")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private LocalDateTime thru;
	
	@Transient
	private String mimeType;
	
	@Transient
	private transient Resource file;
	
	@Transient
	private Boolean overwrite = false;
	
	@Column(name = "field_id")
	private Long fieldId;

	@Column(name = "status", length = 255)
	private String status;

	@Column(name = "component_field_id")
	private Long componentFieldId;

	public FileIdentifierDetail(String fileIdentifierKey, Boolean overwrite ) {
		super();
		this.fileIdentifierKey = fileIdentifierKey;
		this.overwrite = overwrite;
	}
	public FileIdentifierDetail(String fileIdentifierKey, Boolean overwrite,Long documentId,String documentType,Integer serialNo ) {
		super();
		this.fileIdentifierKey = fileIdentifierKey;
		this.overwrite = overwrite;
		this.documentId = documentId;
		this.documentType = documentType;
		this.serialNo=serialNo;

	}

	public FileIdentifierDetail(Long componentId, Long documentId, Long panelComponentId,
			String fieldColumnMappingIdentifierKey, Integer serialNo, Long componentFieldId) {
		super();
		this.componentId = componentId;
		this.documentId = documentId;
		this.panelComponentId = panelComponentId;
		this.fieldColumnMappingIdentifierKey = fieldColumnMappingIdentifierKey;
		this.serialNo = serialNo;
		this.componentFieldId = componentFieldId;
	}
	
	@Transient
	private String panelName;

	@Transient
	private String componentName;

	@Transient
	private String componentFieldName;

	@Transient
	private String panelComponentName;
	
	@Transient
	private String fieldName;
	
	@Transient
	private String createdByName;
	
	@Transient
	private String lastModifiedByName;
	
}

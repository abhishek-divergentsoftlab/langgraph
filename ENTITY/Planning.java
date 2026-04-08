package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "planning", schema = "sales")
public class Planning extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "planning_id", nullable = false)
	private Long planningId;

	@Column(name = "enquiry_id", nullable = false)
	private Long enquiryId;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "owner_id", nullable = false)
	private Long ownerId;

	@Column(name = "reference_number", length = 1000)
	private String referenceNumber;

	@Column(name = "panel_planning_configuration_id", nullable = false)
	private Long panelPlanningConfigurationId;

	@Transient
	private Enquiry enquiry;

	@Transient
	private String panelName;

	@Transient
	private String enquiryNumber; 
	
	@Transient
	private String productName;

	@Transient
	private String customerName;
	
	@Transient
	private String configurationName;

	@Transient
	private String companyName;
	
	@Transient
	private Long componentId;
	
	@Transient
	private Long panelPlanningName;
	
	@Column(name = "status", nullable = false, length = 255)
	private String status;
	
	@Transient
	private Panel panel;

	@Column(name = "panel_planning_id", nullable = false)
	private Long panelPlanningId;
	   

}

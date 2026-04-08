package com.divergentsl.fibc.crm.entity;
 
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
 
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Entity
@Table(name = "enquiry", schema = "sales")
@Getter
@Setter
@NoArgsConstructor
public class Enquiry extends Auditable implements Serializable {
 
	private static final long serialVersionUID = 1L;
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "enquiry_id", nullable = false)
	private Long enquiryId;
 
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
 
	@Column(name = "customer_party_id", nullable = false)
	private Long customerPartyId;
 
	@Column(name = "owner_id", nullable = false)
	private Long ownerId;
 
	@Column(name = "status", length = 255, nullable = false)
	private String status;
 
	@Column(name = "description", length = 255)
	private String description;
 
	@Column(name = "reference_number", length = 1000)
	private String referenceNumber;
	
	@Column(name = "enquiry_number", length = 255)
	private String enquiryNumber;
 
	@Column(name = "quantity", nullable = false)
	private BigDecimal quantity;
	
	@Column(name = "panel_id", nullable = false)
	private Long panelId;
 
	@Column(name = "product_id", nullable = false)
	private Long productId;
 
	@Column (name="sample")
	private Boolean sample = false;
 
	@Column(name = "testing")
	private Boolean testing = false;
	
	@Column(name = "per_item_cost")
	private BigDecimal perItemCost;
 
	@Column(name = "cost_uom_id")
	private Long costUomId;
 
	@Column(name = "per_item_weight")
	private BigDecimal perItemWeight;
 
	@Column(name = "weight_uom_id")
	private Long weightUomId;
 
	@Column(name = "search_query_keyword")
	private String searchQueryKeyword;
 
	@Transient
	private String panelName;
	@Transient
	private String customerPartyName;
	@Transient
	private String productName;
	@Transient
	private String ownerName;
	
	@Transient
	private String companyName;
 
	@Transient
	private List<EnquiryDetail> enquiryDetails;
 
	@Transient
	private List<EnquiryUomDetails> enquiryUomDetails;
	
	@Transient
	private String companyShortName;
	
	@Transient
	private Panel panel;
	
	@Transient
	private String costUomName;
 
	@Transient
	private String weightUomName;
}
 
 
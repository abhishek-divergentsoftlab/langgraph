package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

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
@Table(name = "quotation", schema = "sales")
@Setter
@Getter
@NoArgsConstructor
public class Quotation extends Auditable implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "quotation_id")
	private Long quotationId;

	@Column(name = "enquiry_id")
	private Long enquiryId;

	@Column(name = "customer_id")
	private Long customerId;

	@Column(name = "issue_date")
	private LocalDate issueDate;

	@Column(name = "quotation_name", length = 255)
	private String quotationName;

	@Column(name = "description", length = 1000)
	private String description;

	@Column(name = "status", length = 50)
	private String status;

	@Column(name = "valid_from_date")
	private LocalDate validFromDate;

	@Column(name = "valid_through_date")
	private LocalDate validThroughDate;

	@Column(name = "currency")
	private Long currency;

	@Column(name = "owner_id")
	private Long ownerId;

	@Column(name = "product_id")
	private Long productId;
	
	@Column(name = "conversion_rate")
    private BigDecimal conversionRate;

    @Column(name = "current_rate")
    private BigDecimal currentRate;

    @Column(name = "profit_loss")
    private BigDecimal profitLoss;

    @Column(name = "rates")
    private BigDecimal rates;

    @Column(name = "currency_price")
    private BigDecimal currencyPrice;

    @Column(name = "customer_currency")
    private String customerCurrency;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    
    @Transient
	private List<QuotationAdjustment> quotationAdjustmentList;
    
    @Transient
    private Panel panel;
    
    @Column(name = "panel_id", nullable = false)
    private Long panelId;
    
    @Column(name = "internal_organization_id", nullable = false)
    private Long internalOrganizationId;
    
    @Transient
    private String productName;

    @Transient
    private String panelName;

    @Transient
    private String customerName;

	@Transient
	private String companyName;
	
	@Transient
	private String enquiryName;
	
	@Transient
	private String ownerName;
}
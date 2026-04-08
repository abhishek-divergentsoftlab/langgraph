package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.divergentsl.fibc.crm.enums.OrderType;

@Entity
@Table(name = "sales_order_header", schema = "sales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesOrderHeader extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "order_id", nullable = false)
	private Long orderId;

	@Column(name = "enquiry_id", nullable = false)
	private Long enquiryId;

	@Column(name = "customer_id")
	private Long customerId;
	
	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "owner_id", nullable = false)
	private Long ownerId;

	@Column(name = "order_name", length = 255)
	private String orderName;

	@Column(name = "order_date")
	private LocalDateTime orderDate;

	@Column(name = "order_quantity")
	private BigDecimal orderQuantity;

	@Column(name = "order_quantity_uom_id")
	private Long orderQuantityUomId;

	@Column(name = "actual_dispatch_date")
	private LocalDateTime actualDispatchDate;

	@Column(name = "actual_package_date")
	private LocalDateTime actualPackageDate;

	@Column(name = "actual_complete_production_date")
	private LocalDateTime actualCompleteProductionDate;

	@Column(name = "quotation_id")
	private Long quotationId;

	@Column(name = "rates")
	private BigDecimal rates;

	@Column(name = "bag_weight")
	private BigDecimal bagWeight;

	@Column(name = "bag_weight_uom_id")
	private Long bagWeightUomId;

	@Column(name = "customer_currency", length = 10)
	private String customerCurrency;

	@Column(name = "conversion_rate")
	private BigDecimal conversionRate;

	@Column(name = "order_price")
	private BigDecimal orderPrice;

	@Column(name = "order_price_uom_id")
	private Long orderPriceUomId;

	@Column(name = "customer_order_id", length = 255)
	private String customerOrderId;

	@Column(name = "is_sample_order")
	private Boolean isSampleOrder = false;

	@Column(name = "estimated_dispatch_date")
	private LocalDateTime estimatedDispatchDate;

	@Column(name = "order_number", length = 255)
	private String orderNumber;

	@Column(name = "priority", length = 50)
	private String priority;

	@Column(name = "product_id")
	private Long productId;

	@Column(name = "status", length = 255)
	private String status;

	@Column(name = "description", length = 1000)
	private String description;

	@Column(name = "order_type", length = 50)
	@Enumerated(EnumType.STRING)
	private OrderType orderType;
	
	@Column(name = "parent_order_id", nullable = false)
	private Long parentOrderId;
	
	// Optional: Add @Transient fields like in Enquiry for view/UI purposes
	@Transient
	private String customerName;
	
	@Transient
	private String companyName;

	@Transient
	private String ownerName;

	@Transient
	private String productName;

	@Transient
	private String uomName;

	@Transient
	private String quotationNumber;

	@Transient
	private Enquiry enquiry;

	@Transient
	private Panel panel;

	@Column(name = "panel_id")
	private Long panelId;

	@Transient
	private List<SalesOrderHeaderDetail> salesOrderHeaderDetails;

	@Transient
	private List<SalesOrderHeaderUomDetails> salesOrderHeaderUomDetails;
}

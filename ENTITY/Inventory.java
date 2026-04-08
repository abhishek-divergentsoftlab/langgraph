package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventory", schema = "inv")
public class Inventory extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inventory_id", nullable = false)
	private Long inventoryId;

	@Column(name = "inventory_name")
	private String inventoryName;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "product_id")
	private Long productId;

	@Column(name = "internal_organization_id")
	private Long internalOrganizationId;

	@Column(name = "facility_id")
	private Long facilityId;

	@Column(name = "lot")
	private String lot;

	@Column(name = "status", length = 255, nullable = false)
	private String status;

	@Column(name = "expire_date")
	private Date expireDate;

	@Column(name = "quantity_on_hand")
	private BigDecimal quantityOnHand;

	@Column(name = "quantity_to_hand_promise")
	private BigDecimal quantityToHandPromise;

	@Column(name = "accounting_quantity")
	private BigDecimal accountingQuantity;

	@Column(name = "owner_id", nullable = false)
	private Long ownerId;

	@Column(name = "uom_id")
	private Long uomId;

	@Column(name = "quantity")
	private BigDecimal quantity;

	@Transient
	private String productName;

	@Transient
	private String facilityName;

	@Transient
	private String uomName;

	@Transient
	private String internalOrganizationName;

	@Column(name = "qc_status")
	private String qcStatus;

	@Transient
	private Long productTypeId;
}
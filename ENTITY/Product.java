package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "product", schema = "inv")
public class Product extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_id", nullable = false)
	private Long productId;

	@Column(name = "product_name", nullable = false, length = 500)
	private String productName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "product_key", nullable = false, length = 255)
	private String productKey;

	@Column(name = "product_internal_name", length = 255)
	private String productInternalName;

	@Column(name = "product_short_name", length = 255)
	private String productShortName;

	@Column(name = "product_code", length = 255)
	private String productCode;

	@Column(name = "product_type_id", nullable = false)
	private Long productTypeId;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "uom_id", nullable = false)
	private Long uomId;

	@Transient
	private String productTypeName;

	@Transient
	private String uomName;

}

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
@Table(name = "product_attribute", schema = "inv")
public class ProductAttribute extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_attribute_id")
	private Long productAttributeId;

	@Column(name = "product_attribute_key", nullable = false, length = 255)
	private String productAttributeKey;

	@Column(name = "product_id", nullable = false)
	private Long productId;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "product_attribute_type_id", nullable = false)
	private Long productAttributeTypeId;

	@Column(name = "value", length = 255)
	private String value;

	@Transient
	private String attributeName;

	@Transient
	private String productName;
}
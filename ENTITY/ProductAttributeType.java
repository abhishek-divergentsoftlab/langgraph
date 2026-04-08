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
@Getter
@Setter
@NoArgsConstructor
@Table(name = "product_attribute_type", schema = "master")
public class ProductAttributeType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_attribute_type_id")
	private Long productAttributeTypeId;

	@Column(name = "product_attribute_type_key", nullable = false, length = 255)
	private String productAttributeTypeKey;

	@Column(name = "attribute_name", nullable = false, length = 255)
	private String attributeName;

	@Column(name = "description", length = 500)
	private String description;
}

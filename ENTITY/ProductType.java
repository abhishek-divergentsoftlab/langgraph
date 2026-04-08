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
@Table(name = "product_type", schema = "master")
public class ProductType extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_type_id")
	private Long productTypeId;

	@Column(name = "product_type_name", nullable = false, length = 255)
	private String productTypeName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "product_type_key", nullable = false, length = 255)
	private String productTypeKey;

}

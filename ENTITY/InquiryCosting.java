package com.divergentsl.fibc.crm.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "inquiry_costing")
public class InquiryCosting extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "inquiry_costing_id")
	private Long inquiryCostingId;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "costing_id")
	private Long costingId;

	@Column(name = "calculate_cost_value")
	private BigDecimal calculateCostValue;

}

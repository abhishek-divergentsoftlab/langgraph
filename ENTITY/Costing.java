package com.divergentsl.fibc.crm.entity;

import java.math.BigDecimal;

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
@Table(name = "costing", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
public class Costing extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "costing_id")
	private Long costingId;

	@Column(name = "costing_key")
	private String costingKey;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "costing_name")
	private String costingName;

	@Column(name = "description")
	private String description;

	@Column(name = "cost_value")
	private BigDecimal costValue;

	@Column(name = "costing_type_id")
	private Long costingTypeId;

	@Column(name = "cost_category_type")
	private String costCategoryType;

	@Transient
	private String costingTypeName;
	
	@Column(name = "currency_uom_id")
	private Long currencyUomId;
	
	@Column(name = "version")
	private String version ;

	@Transient
	private String uomName;



	public void incrementVersion() {
		if (version != null && version.startsWith("v")) {
			try {
				int next = Integer.parseInt(version.substring(1)) + 1;
				this.version = "v" + next;
			} catch (NumberFormatException e) {
				this.version = "v1";
			}
		} else {
			this.version = "v1";
		}
	}
}

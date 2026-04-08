package com.divergentsl.fibc.crm.entity;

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
@Table(name = "component_field_formula", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentFieldFormula extends Auditable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_field_formula_id")
	private Long componentFieldFormulaId;

	@Column(name = "formula_type")
	private String formulaType;

	@Column(name = "formula")
	private String formula;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "component_field_id")
	private Long componentFieldId;
	
	@Transient
	private String componentFieldDescription;
	
	@Transient
	private Function function;

	@Transient
	private String formulaKey;

	@Transient
	private String formulaValue;

	public ComponentFieldFormula(Long componentFieldFormulaId,
								 String formulaType,
								 String formula,
								 Long organizationId,
								 Long componentFieldId) {
		super();
		this.componentFieldFormulaId = componentFieldFormulaId;
		this.formulaType = formulaType;
		this.formula = formula;
		this.organizationId = organizationId;
		this.componentFieldId = componentFieldId;
	}

}

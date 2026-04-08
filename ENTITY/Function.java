package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dynamic_function", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class Function extends Auditable implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "function_id")
	private Long functionId;

	@NotEmpty(message = "{error.function.name.is.required}")
	@Column(name = "function_name", nullable = false)
	private String functionName;

	@NotEmpty(message = "{error.function.description.is.required}")
	@Column(name = "description", nullable = false)
	private String description;

	@Column(name = "function_key", nullable = false)
	private String functionKey;

	@NotEmpty(message = "{error.function.type.is.required}")
	@Column(name = "function_type", nullable = false)
	private String functionType;

	@NotEmpty(message = "{error.function.body.is.required}")
	@Column(name = "function_body", nullable = false)
	private String functionBody;

	@NotEmpty(message = "{error.function.apply.type.is.required}")
	@Column(name = "function_apply_type", nullable = false)
	private String functionApplyType;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	
	@Column(name = "display_function_apply_type", nullable = false)
	private String displayFunctionApplyType;

	@Column(name = "display_function_type", nullable = false)
	private String displayFunctionType;

	public Function(Long functionId, String functionName, String description, String functionKey,
					String functionType, String functionBody, String functionApplyType,
					Long organizationId, String displayFunctionApplyType, String displayFunctionType) {
		super();
		this.functionId = functionId;
		this.functionName = functionName;
		this.description = description;
		this.functionKey = functionKey;
		this.functionType = functionType;
		this.functionBody = functionBody;
		this.functionApplyType = functionApplyType;
		this.organizationId = organizationId;
		this.displayFunctionApplyType = displayFunctionApplyType;
		this.displayFunctionType = displayFunctionType;
	}



}

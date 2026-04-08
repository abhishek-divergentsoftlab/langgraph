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
@Setter
@Getter
@Table(name="calculation_method",schema = "qc")
@NoArgsConstructor
public class CalculationMethod extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "calculation_method_Id")
    private Long calculationMethodId;

    @Column(name = "organization_id")
    private Long organizationId;

    @NotEmpty(message = "{error.calculation.method.name.empty}")
    @Column(name = "calculation_method_name")
    private String calculationMethodName;

    @NotEmpty(message = "{error.description.empty}")
    @Column(name = "description")
    private String description;

    @Column(name = "formula")
    private String formula;

    @Column(name = "product_attribute_key")
    private String productAttributeKey;

    @NotEmpty(message = "{error.calculation.type.empty}")
    @Column(name = "calculation_type")
    private String calculationType;

    @Column(name = "value")
    private Long value;

    @Column(name = "parameter_one")
    private Long parameterOne;

    @Column(name = "parameter_two")
    private String parameterTwo;

    @Column(name = "relation")
    private String relation;

    @Column(name = "calculation_method_key")
    private String calculationMethodKey;
}
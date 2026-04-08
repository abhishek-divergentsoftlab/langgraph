package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import com.divergentsl.fibc.crm.enums.AggregationFunction;
import com.divergentsl.fibc.crm.enums.FieldStage;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "component_field", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentField extends Auditable implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "component_field_id")
	private Long componentFieldId ;

	@Column(name = "component_field_key")
	private String componentFieldKey;

	@Column(name = "component_id")
	private Long componentId;

	@Column(name = "organization_id")
	private Long organizationId;

	@Column(name = "description")
	private String description;

	@Column(name = "serial_no")
	private Integer serialNo;

	@Column(name = "field_id")
	private Long fieldId;

	@Column(name = "min_length")
	private Integer minLength;

	@Column(name = "max_length")
	private Integer maxLength;

	@Column(name = "is_required")
	private Boolean required = true;

	@Column(name = "regex")
	private String regex;

	@Column(name = "default_value")
	private String defaultValue;
	@Transient
	private List<ComponentFieldFormat> componentFieldFormatList;
	@Transient
	private List<ComponentFieldFormula>componentFieldFormulaList;
	@Transient
	private List<ComponentFieldValidation>componentFieldValidationList;
	@Transient
	private List<FieldValidationMessage> fieldValidationMessages;
	@Transient
	private Field field;

	@Transient
	private String fieldName;
	
	@Transient
	private Object value;
	
	@Transient
	private String displayValue;
	
	@Transient
	private Integer indexNo;

	@Transient
	private String fieldTypeKey;

	@Column(name = "display_min_length")
	private String displayMinLength;

	@Column(name = "display_max_length")
	private String displayMaxLength;

	@Column(name = "display_default_value")
	private String displayDefaultValue;
	
	@Column(name = "create_stage")
	private FieldStage createStage = FieldStage.EDITABLE;
	
	@Column(name = "edit_stage")
	private FieldStage editStage = FieldStage.EDITABLE;
	
	@Column(name = "view_stage")
	private FieldStage viewStage = FieldStage.VISIBLE;
	
	@Column(name = "default_field_configuration_id")
	private Long defaultFieldConfigurationId;
	
	@Transient
	private Boolean isValid = true;

	@Column(name = "is_summary_field")
	private Boolean isSummaryField = false;

	@Column(name = "is_summary_aggregation")
	private Boolean isSummaryAggregation = false;

	@Column(name = "label_aggregation")
	private String labelAggregation;

	@Column(name = "aggregation_function")
	private AggregationFunction aggregationFunction = AggregationFunction.SUM;
	
	@Column(name = "summary_field_serial_no")
	private Integer summaryFieldSerialNo = 0;
	
	@Transient
	private Long enquiryDetailId;
	
	@Transient
	private Boolean isFormattedValue = false;
	
	@Transient
	private Long appledUomId;

	@Column(name = "attribute_type_key")
	private String attributeTypeKey;
	
	@Column(name = "version")
	private String version;
	
	@Transient
	private String fileIdentifierKey;
	
	@Transient
    private String uuid = UUID.randomUUID().toString();

	@Column(name = "diagram_3d_attribute_key", length = 255)
	private String diagram3dAttributeKey;
	
	@Column(name = "is_calculation_field")
	private Boolean isCalculationField = false;

	public ComponentField(Long componentFieldId, String componentFieldKey, Long componentId,
						  Long organizationId, String description, Integer serialNo, Long fieldId,
						  Integer minLength, Integer maxLength, Boolean required, String regex,
						  String defaultValue, String displayMinLength, String displayMaxLength,
						  String displayDefaultValue, FieldStage createStage, FieldStage editStage,
						  FieldStage viewStage, Long defaultFieldConfigurationId, Boolean isSummaryField,
						  Boolean isSummaryAggregation, String labelAggregation, AggregationFunction aggregationFunction,
						  Integer summaryFieldSerialNo, String attributeTypeKey, String version,
						  String diagram3dAttributeKey, Boolean isCalculationField) {
		super();
		this.componentFieldId = componentFieldId;
		this.componentFieldKey = componentFieldKey;
		this.componentId = componentId;
		this.organizationId = organizationId;
		this.description = description;
		this.serialNo = serialNo;
		this.fieldId = fieldId;
		this.minLength = minLength;
		this.maxLength = maxLength;
		this.required = required;
		this.regex = regex;
		this.defaultValue = defaultValue;
		this.displayMinLength = displayMinLength;
		this.displayMaxLength = displayMaxLength;
		this.displayDefaultValue = displayDefaultValue;
		this.createStage = createStage;
		this.editStage = editStage;
		this.viewStage = viewStage;
		this.defaultFieldConfigurationId = defaultFieldConfigurationId;
		this.isSummaryField = isSummaryField;
		this.isSummaryAggregation = isSummaryAggregation;
		this.labelAggregation = labelAggregation;
		this.aggregationFunction = aggregationFunction;
		this.summaryFieldSerialNo = summaryFieldSerialNo;
		this.attributeTypeKey = attributeTypeKey;
		this.version = version;
		this.diagram3dAttributeKey = diagram3dAttributeKey;
		this.isCalculationField = isCalculationField;
	}


}

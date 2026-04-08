package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Entity
@Table(name = "field_configuration", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class FieldConfiguration extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "field_configuration_id", nullable = false)
    private Long fieldConfigurationId;

    @Column(name = "organization_id" , nullable = false )
    private Long organizationId;

    @Column(name = "field_configuration_key" , nullable = false)
    private String fieldConfigurationKey;

    @Column(name = "field_configuration_name")
    private String fieldConfigurationName;

    @Column(name = "description")
    private String description;

    @Column(name = "field_id" , nullable = false)
    private Long fieldId;

    @Column(name = "field_configuration_type_id" , nullable = false)
    private Long fieldConfigurationTypeId;

    @Column(name = "value" , nullable = false)
    private String value;

    @Transient
    private String fieldConfigurationTypeName;

    @Transient
    private String fieldConfigurationTypeKey;

    public FieldConfiguration(Long fieldConfigurationId,
                              Long organizationId,
                              String fieldConfigurationKey,
                              String fieldConfigurationName,
                              String description,
                              Long fieldId,
                              Long fieldConfigurationTypeId,
                              String value) {
        super();
        this.fieldConfigurationId = fieldConfigurationId;
        this.organizationId = organizationId;
        this.fieldConfigurationKey = fieldConfigurationKey;
        this.fieldConfigurationName = fieldConfigurationName;
        this.description = description;
        this.fieldId = fieldId;
        this.fieldConfigurationTypeId = fieldConfigurationTypeId;
        this.value = value;
    }


}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

@Entity
@Table(name = "component_function_mapping", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class ComponentFunctionMapping extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "component_function_mapping_id")
    private Long componentFunctionMappingId;
    @Column(name = "component_function_mapping_key", nullable = false)
    private String componentFunctionMappingKey;
    @Column(name = "component_function_mapping_name", nullable = false)
    private String componentFunctionMappingName;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    @Column(name = "description", nullable = false, length = 500)
    private String description;
    @Column(name = "apply_type", nullable = false, length = 500)
    private String applyType;
    @Column(name = "component_id", nullable = false)
    private Long componentId;
    @Column(name = "function_id", nullable = false)
    private Long functionId;
    @Transient
    private String functionName;
    
    @Transient
    private Function functionObj;

    // Constructor with only main entity fields
    public ComponentFunctionMapping(Long componentFunctionMappingId,
                                    String componentFunctionMappingKey,
                                    String componentFunctionMappingName,
                                    Long organizationId,
                                    String description,
                                    String applyType,
                                    Long componentId,
                                    Long functionId) {
        super();
        this.componentFunctionMappingId = componentFunctionMappingId;
        this.componentFunctionMappingKey = componentFunctionMappingKey;
        this.componentFunctionMappingName = componentFunctionMappingName;
        this.organizationId = organizationId;
        this.description = description;
        this.applyType = applyType;
        this.componentId = componentId;
        this.functionId = functionId;
    }
}

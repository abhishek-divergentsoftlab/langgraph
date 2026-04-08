package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_component_mapping", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class PanelComponentMapping extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_component_mapping_id")
    private Long panelComponentMappingId;
    @Column(name = "panel_component_id", nullable = false)
    private Long panelComponentId;
    @Column(name = "component_id", nullable = false)
    private Long componentId;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    @Column(name = "panel_component_mapping_key", nullable = false)
    private String panelComponentMappingKey;
    @Column(name = "version", nullable = false)
    private String version;
    @Column(name = "serial_no")
    private Integer serialNo;
    
    @Transient
    private String panelComponentName;
    @Transient
    private String componentName;

    @Column(name = "is_visible")
    private Boolean isVisible = Boolean.TRUE;

    public PanelComponentMapping(Long panelComponentMappingId,
                                 Long panelComponentId,
                                 Long componentId,
                                 Long organizationId,
                                 String panelComponentMappingKey,
                                 String version,
                                 Integer serialNo,
                                 Boolean isVisible) {
        this.panelComponentMappingId = panelComponentMappingId;
        this.panelComponentId = panelComponentId;
        this.componentId = componentId;
        this.organizationId = organizationId;
        this.panelComponentMappingKey = panelComponentMappingKey;
        this.version = version;
        this.serialNo = serialNo;
        this.isVisible = isVisible;
    }
    
}

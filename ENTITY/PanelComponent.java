package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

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
@Table(name = "Panel_component", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelComponent extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_component_id")
    private Long panelComponentId;
    @Column(name = "panel_component_key", nullable = false)
    private String panelComponentKey;
    @Column(name = "panel_id", nullable = false)
    private Long panelId;
    @Column(name = "organization_id", nullable = true)
    private Long organizationId;
    @Column(name = "panel_component_name", nullable = false)
    private String panelComponentName;
    @Column(name = "description", length = 500)
    private String description;
    @Column(name = "serial_no")
    private Integer serialNo;
    @Column(name = "component_layout_id")
    private Long componentLayoutId;
    @Column(name = "panel_component_group_id")
    private Long panelComponentGroupId;
    private String version;
    @Column(name = "status")
    private String status;
    @Column(name = "is_live")
    private Boolean isLive = false;
    @Transient
    private String panelName;
    @Transient
    private List<Component>componentList;
    @Transient
    private PanelComponentLayout panelComponentLayout;
    @Transient
    private PanelComponentGroup panelComponentGroup;
    
    @Transient
    private Boolean mapped;
    @Transient
    private Long panelComponentMappingID;
    @Transient
    private String panelComponentLayoutName;
    @Transient
    private String panelComponentGroupName;

    @Column(name = "is_visible")
    private Boolean isVisible = Boolean.TRUE;
    
    @Transient
    private transient Map<Long, Object> componentDescription = new HashMap<>();
    
    @Transient
    private String uuid = UUID.randomUUID().toString();

    @Column(name = "diagram_3d_attribute_key", length = 255)
    private String diagram3dAttributeKey;

    public PanelComponent(Long panelComponentId,
                          String panelComponentKey,
                          Long panelId,
                          Long organizationId,
                          String panelComponentName,
                          String description,
                          Integer serialNo,
                          Long componentLayoutId,
                          Long panelComponentGroupId,
                          String version,
                          String status,
                          Boolean isLive,
                          Boolean isVisible,
                          String diagram3dAttributeKey) {
        super();
        this.panelComponentId = panelComponentId;
        this.panelComponentKey = panelComponentKey;
        this.panelId = panelId;
        this.organizationId = organizationId;
        this.panelComponentName = panelComponentName;
        this.description = description;
        this.serialNo = serialNo;
        this.componentLayoutId = componentLayoutId;
        this.panelComponentGroupId = panelComponentGroupId;
        this.version = version;
        this.status = status;
        this.isLive = isLive;
        this.isVisible = isVisible;
        this.diagram3dAttributeKey = diagram3dAttributeKey;
    }
}

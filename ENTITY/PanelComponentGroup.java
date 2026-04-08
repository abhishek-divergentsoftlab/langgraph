package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_component_group", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelComponentGroup extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_component_group_id")
    private Long panelComponentGroupId;
    @Column(name = "organization_id" ,nullable = false)
    private Long organizationId;
    @Column(name = "description", length = 500,nullable = false)
    private String description;
    @Column(name = "serial_no",nullable = false)
    private Integer serialNo;
    @Column(name = "group_name",nullable = false)
    private String groupName;
    @Column(name = "group_key",nullable = false)
    private String groupKey;

    public PanelComponentGroup(Long panelComponentGroupId,
                               Long organizationId,
                               String description,
                               Integer serialNo,
                               String groupName,
                               String groupKey) {
        super();
        this.panelComponentGroupId = panelComponentGroupId;
        this.organizationId = organizationId;
        this.description = description;
        this.serialNo = serialNo;
        this.groupName = groupName;
        this.groupKey = groupKey;
    }
}

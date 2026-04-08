package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_planning_configuration", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelPlanningConfiguration extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_planning_configuration_id")
    private Long panelPlanningConfigurationId;

    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "panel_id",nullable = false)
    private Long panelId;

    @Column(name= "organization_id")
    private Long organizationId;

    @Column(name = "panel_planning_configuration_key", nullable = false)
    private String panelPlanningConfigurationKey;
    
    @Column(name = "panel_planning_id")
  	private Long panelPlanningId;
    
    @Transient
    private String panelPlanningName;

    @Transient
    private String panelName;

    public PanelPlanningConfiguration(Long panelPlanningConfigurationId, String name, Long panelId,
                                      Long organizationId,
                                      String panelPlanningConfigurationKey, Long panelPlanningId) {
        super();
        this.panelPlanningConfigurationId = panelPlanningConfigurationId;
        this.name = name;
        this.panelId = panelId;
        this.organizationId = organizationId;
        this.panelPlanningConfigurationKey = panelPlanningConfigurationKey;
        this.panelPlanningId = panelPlanningId;
    }

}

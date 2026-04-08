package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_component_layout", schema = "master")
@Getter
@Setter
@NoArgsConstructor
public class PanelComponentLayout extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_component_layout_id")
    private Long panelComponentLayoutId;
    @Column(name = "layout_name", nullable = false)
    private String layoutName;
    @Column(name = "component_layout_key", nullable = false)
    private String componentLayoutKey;
    @Column(name = "description", length = 500)
    private String description;
	
    public PanelComponentLayout(Long panelComponentLayoutId, String layoutName, String componentLayoutKey,
			String description) {
		super();
		this.panelComponentLayoutId = panelComponentLayoutId;
		this.layoutName = layoutName;
		this.componentLayoutKey = componentLayoutKey;
		this.description = description;
	}
    
    

}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_uom", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelUom extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_uom_id",nullable = false)
    private Long panelUomId;
    @Column(name = "panel_id",nullable = false)
    private Long panelId;
    @Column(name = "uom_id",nullable = false)
    private Long uomId;
    @Column(name = "uom_type_id",nullable = false)
    private Long uomTypeId;
    @Column(name = "panel_uom_name",nullable = false)
    private String panelUomName;
    @Column(name = "description", length = 500)
    private String description;
    @Column(name="organization_id")
    private Long organizationId;
    @Column(name = "version")
    private String version;

    @Transient
    private String uomName;
    @Transient
    private String uomTypeName;
    @Transient
    private Uom uom;

    public PanelUom(Long panelUomId, Long panelId, Long uomId, Long uomTypeId,
                    String panelUomName, String description, Long organizationId, String version) {
        super();
        this.panelUomId = panelUomId;
        this.panelId = panelId;
        this.uomId = uomId;
        this.uomTypeId = uomTypeId;
        this.panelUomName = panelUomName;
        this.description = description;
        this.organizationId = organizationId;
        this.version = version;
    }



}

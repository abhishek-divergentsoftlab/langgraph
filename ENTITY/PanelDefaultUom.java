package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "panel_default_uom", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelDefaultUom extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_default_uom_id")
    private Long panelDefaultUomId;
    @Column(name = "panel_id",nullable = false)
    private Long panelId;
    @Column(name = "uom_id",nullable = false)
    private Long uomId;
    @Column(name = "uom_type_id",nullable = false)
    private Long uomTypeId;
    @Column(name = "panel_default_uom_name",nullable = false)
    private String panelDefaultUomName;
    @Column(name="description",nullable = false,length = 500)
    private String description;
    @Column(name="version")
    private String version;

    @Transient
    private String uomName;
    @Transient
    private String uomTypeName;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Transient
    private Uom uom;
    @Transient
    private List<PanelUomConverter> panelUomConverterList;

    public PanelDefaultUom(Long panelDefaultUomId, Long panelId, Long uomId, Long uomTypeId,
                           String panelDefaultUomName, String description, String version,
                           Long organizationId) {
        super();
        this.panelDefaultUomId = panelDefaultUomId;
        this.panelId = panelId;
        this.uomId = uomId;
        this.uomTypeId = uomTypeId;
        this.panelDefaultUomName = panelDefaultUomName;
        this.description = description;
        this.version = version;
        this.organizationId = organizationId;
    }

}

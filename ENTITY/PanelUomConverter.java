package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "panel_uom_converter", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelUomConverter extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_uom_converter_id")
    private Long panelUomConverterId;
    @Column(name = "panel_uom_id",nullable = false)
    private Long panelUomId;
    @Column(name = "panel_default_uom_id",nullable = false)
    private Long panelDefaultUomId;
    @Column(name = "organization_id",nullable = false)
    private Long organizationId;
    @Column(name = "formula",nullable = false)
    private String formula;
    @Column(name = "panel_id",nullable = false)
    private Long panelId;
    @Column(name = "reverse_formula")
    private String reverseFormula;

    @Transient
    private PanelUom panelUom;
    @Transient
    private String panelUomName;
    @Transient
    private String panelDefaultUomName;

    public PanelUomConverter(Long panelUomConverterId, Long panelUomId, Long panelDefaultUomId,
                             Long organizationId, String formula, Long panelId, String reverseFormula) {
        super();
        this.panelUomConverterId = panelUomConverterId;
        this.panelUomId = panelUomId;
        this.panelDefaultUomId = panelDefaultUomId;
        this.organizationId = organizationId;
        this.formula = formula;
        this.panelId = panelId;
        this.reverseFormula = reverseFormula;
    }






}

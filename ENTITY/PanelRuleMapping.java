package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "panel_rule_mapping", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class PanelRuleMapping extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_rule_mapping_id")
    private Long panelRuleMappingId;
    @Column(name = "panel_id", nullable = false)
    private Long panelId;
    @Column(name = "rule_id", nullable = false)
    private Long ruleId;
    @Transient
    private String panelName;
    @Transient
    private String ruleName;

    public PanelRuleMapping(Long panelRuleMappingId, Long panelId, Long ruleId) {
        super();
        this.panelRuleMappingId = panelRuleMappingId;
        this.panelId = panelId;
        this.ruleId = ruleId;
    }


}

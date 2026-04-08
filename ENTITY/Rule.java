package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "rule", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class Rule extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id")
    private Long ruleId;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    @Column(name = "rule_key", nullable = false)
    private String ruleKey;
    @Column(name = "rule_name", nullable = false)
    private String ruleName;
    @Column(name = "description", length = 500)
    private String description;
    @Column(name = "rule_file_name", nullable = false)
    private String ruleFileName;
    @Column(name = "rule_file_path", nullable = false, length = 1000)
    private String ruleFilePath;
    @Column(name = "version", nullable = false)
    private String version;
    @Column(name = "actual_file_name")
    private String actualFileName;
    @Transient
    private Boolean mapped;
    @Transient
    private Long panelRuleMappingID;


}

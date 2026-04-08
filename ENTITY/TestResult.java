package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "test_result",schema = "qc")
@Getter
@Setter
@NoArgsConstructor
public class TestResult extends  Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_result_id")
    private Long testResultId;

    @Column(name = "title")
    private String title;

    @Column(name = "final_result")
    private String finalResult;

    @Column(name = "conclusion")
    private String conclusion;

    @Column(name = "observation_id")
    private Long observationId;

    @Column(name = "organization_id")
    private Long organizationId;

    @Column(name = "status")
    private String status;


    @Column(name = "panel_id")
    private Long panelId;


    @Transient
    private Panel panel;

}

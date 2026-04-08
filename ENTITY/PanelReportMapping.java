package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
@Entity
@Table(name = "panel_report_mapping", schema = "config")
@Getter
@Setter
@NoArgsConstructor
public class PanelReportMapping extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_report_mapping_id")
    private Long panelReportMappingId;
    @Column(name = "panel_id", nullable = false)
    private Long panelId;
    @Column(name = "report_id", nullable = false)
    private Long reportId;
    @Transient
    private String panelName;
    @Transient
    private String reportName;

    public PanelReportMapping(Long panelReportMappingId, Long panelId, Long reportId) {
        this.panelReportMappingId = panelReportMappingId;
        this.panelId = panelId;
        this.reportId = reportId;
    }


}

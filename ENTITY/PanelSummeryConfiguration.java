package com.divergentsl.fibc.crm.entity;

import com.divergentsl.fibc.crm.domain.PanelSummeryFieldConfigurationDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "panel_summery_configuration", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class PanelSummeryConfiguration extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "panel_summery_configuration_id", nullable = false)
    private Long panelSummeryConfigurationId;

    @Column(name = "organization_id" , nullable = false )
    private Long organizationId;

    @Column(name = "description")
    private String description;

    @Column(name = "tittle")
    private String tittle;

    @Column(name = "serial_no")
    private Integer serialNo;

    @Column(name = "status")
    private String status;


    @Column(name = "panel_id" , nullable = false)
    private Long panelId;

   @Transient
   List<PanelSummeryFieldConfigurationDto> panelSummeryFieldConfigurationDtoList;
   
   @Transient
   private List<PanelSummeryFieldConfiguration> panelSummeryFieldConfigurations = new ArrayList<>();

   @Column(name = "component_header_name")
   private String componentHeaderName;

   @Column(name = "version")
   private String version;

}

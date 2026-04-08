package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "dashboard_config", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class DashBoardConfig extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dashboard_config_id", nullable = false)
    private Long dashBoardConfigId;
    @NotBlank(message = "Dashboard Config Name must not be blank")
    @Column(name = "dashboard_config_name")
    private String dashBoardConfigName;
    @Column(name = "dashboard_key")
    private String dashBoardConfigKey;
    private String description;
    private String serialNo;
    private String status;
    private String version;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Transient
    private List<DashBoardCardConfig> dashBoardCardConfigList;

}

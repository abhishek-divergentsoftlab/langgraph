package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_dashboard_mapping", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class UserDashboardMapping extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_dashboard_mapping_id", nullable = false)
    private Long userDashBoardMappingId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "dashboard_Config_id", nullable = false)
    private Long dashBoardConfigId;

    @Column(name = "serial_no")
    private Integer serialNo;

    @Column(name = "from_date")
    private LocalDateTime fromDate;

    @Column(name = "to_date")
    private LocalDateTime toDate;

    @Column(name = "status")
    private String status;

    @Column(name = "is_default_dashboard")
    private Boolean isDefaultDashboard = false;

    @Column(name = "version")
    private String version;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    @Transient
    private String dashBoardConfigName;
    @Transient
    private String dashBoardConfigKey;
    @Transient
    private String userName;

}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "report_user_access_mapping")
@Getter
@Setter
@NoArgsConstructor
public class ReportUserAccessMapping extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "report_user_access_mapping_id")
    private Long reportUserAccessMappingId;
    @Column(name = "report_id", nullable = false)
    private Long reportId;
    @Column(name = "user_id", nullable = false)
    private Long userId;
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
}

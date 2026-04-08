package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entity representing the mapping between an employee and an internal organization.
 * Each mapping defines the internal organization the employee belongs to within a larger organization.
 * Supports soft deletion and tracking of default mappings per employee.
 */
@Entity
@Table(name = "employee_internal_organization_mapping", schema = "administration")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeInternalOrganizationMapping extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Primary key for the mapping.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_internal_organization_mapping_id", nullable = false)
    private Long employeeInternalOrganizationMappingId;

    /**
     * Foreign key referencing the employee (party_id in party table).
     */
    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    /**
     * Foreign key referencing the internal organization (party_id in party table).
     */
    @Column(name = "internal_organization_id", nullable = false)
    private Long internalOrganizationId;

    /**
     * Foreign key referencing the parent organization.
     */
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    /**
     * The date when the mapping started or was created.
     * Usually set to current timestamp during creation.
     */
    @Column(name = "from_date")
    private LocalDateTime fromDate;

    /**
     * The date when the mapping was deactivated (soft deleted).
     * Only set when isActive = false.
     */
    @Column(name = "thru_date")
    private LocalDateTime thruDate;

    /**
     * Indicates whether this mapping is the default internal organization for the employee.
     * Only one active default mapping should exist per employee.
     */
    @Column(name = "is_default_internal_organization")
    private Boolean isDefaultInternalOrganization = false;

    @Transient
    private String companyName;

    @Transient
    private String employeeName;

}

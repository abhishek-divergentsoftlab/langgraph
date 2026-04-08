package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Entity representing the mapping between an employee and a department within an organization.
 *
 * An employee can be associated with multiple departments,
 * but only one can be marked as the default at any time.
 * Supports soft delete and audit tracking.
 */
@Entity
@Table(name = "employee_department_mapping", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
public class EmployeeDepartmentMapping extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Primary key: Unique identifier for the mapping.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_department_mapping_id")
    private Long employeeDepartmentMappingId;

    /**
     * Foreign key: ID of the employee.
     */
    @Column(name = "employee_id", nullable = false)
    private Long employeeId;

    /**
     * Foreign key: ID of the department.
     */
    @Column(name = "department_id", nullable = false)
    private Long departmentId;

    /**
     * Organization to which the employee and department belong.
     */
    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    /**
     * The date when the mapping started or was created.
     * Set to current timestamp when created.
     */
    @Column(name = "from_date")
    private LocalDateTime fromDate;

    /**
     * The date when the mapping was soft-deleted.
     * Set when isActive = false.
     */
    @Column(name = "thru_date")
    private LocalDateTime thruDate;

    /**
     * Indicates whether this mapping is the default department for the employee.
     * Only one mapping should have this as true per employee.
     */
    @Column(name = "is_default_department")
    private Boolean isDefaultDepartment;

    @Transient
    private String departmentName;
}

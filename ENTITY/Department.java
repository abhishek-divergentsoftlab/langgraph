package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "department", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
public class Department extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Long departmentId;

    @NotBlank(message = "{error.department.request.name.empty}")
    @Column(name = "department_name", nullable = false)
    private String departmentName;

    @NotBlank(message = "{error.department.request.code.empty}")
    @Column(name = "department_code", nullable = false, unique = true)
    private String departmentCode;

    @NotBlank(message = "{error.department.request.description.empty}")
    @Column(name = "description")
    private String description;

    @NotNull(message = "{error.department.request.headOfDepartmentPartyId.empty}")
    @Column(name = "head_of_department_party_id")
    private Long headOfDepartmentPartyId;

    @NotBlank(message = "{error.department.request.location.empty}")
    @Column(name = "location")
    private String location;

    @Column(name = "status")
    private String status;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Transient
    private String headOfDepartmentName;

}

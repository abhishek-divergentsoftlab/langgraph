package com.divergentsl.fibc.crm.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "party_relation_mapping", schema = "administration")
@Getter
@Setter
@NoArgsConstructor
public class PartyRelationMapping extends Auditable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long partyRelationMappingId;

	@NotNull(message = "Employee ID cannot be null")
	@Column(name = "employee_id", nullable = false)
	private Long employeeId;
	
	@NotNull(message = "{relation.employee.id.notnull}")
	@Column(name = "relation_employee_id", nullable = false)
	private Long relationEmployeeId;
	
	@NotNull(message = "{mapping.type.id.notnull}")
	@Column(name = "mapping_type_id", nullable = false)
	private Long mappingTypeId;
	
	@NotNull(message = "{from.date.notnull}")
	@Column(name = "from_date", nullable = false)
	private LocalDateTime fromDate;
	
	@Column(name = "thru_date")
	private LocalDateTime thruDate;
	
	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
	
	@Transient
	private String mappingTypeName;
	
	@Transient
	private String employeeName;
	
	@Transient
	private String relationEmployeeName;
	
	@Transient
	private String createdByName;
	
	@Transient
	private String updatedByName;
	
}

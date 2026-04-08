package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.time.LocalDate;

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
@Table(name = "dynamic_report_user_mapping", schema="config")
@Getter
@Setter
@NoArgsConstructor
public class DynamicReportUserMapping extends Auditable implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dynamic_report_user_mapping_id")
    private Long id;

    @NotNull(message = "Report Config ID cannot be null")
    @Column(name = "dynamic_report_config_id", nullable = false)
    private Long dynamicReportConfigId;

    @NotNull(message = "From date cannot be null")
    @Column(name = "from_date", nullable = false)
    private LocalDate fromDate;

    @Column(name = "thru_date")
    private LocalDate thruDate;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;
    
    @NotNull(message = "User ID cannot be null")
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    @Transient
    private String dynamicReportConfigName;
    
    @Transient
    private String createdByName;
}

package com.divergentsl.fibc.crm.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "report", schema = "config")
@Setter
@Getter
@NoArgsConstructor
public class Report extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "report_id", nullable = false)
	private Long reportId;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;

	@Column(name = "report_key", nullable = false)
	private String reportKey;

	@Column(name = "report_name", nullable = false)
	private String reportName;

	@Column(name = "description", nullable = false, length = 500)
	private String description;

	@Column(name = "jasper_report_file_path", nullable = false, length = 2000)
	private String jasperReportFilePath;

	@Column(name = "jasper_report_file_name", nullable = false)
	private String jasperReportFileName;

	@Column(name = "from_date")
	private LocalDateTime fromDate;

	@Column(name = "thru")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
	private LocalDateTime thru;

	@Column(name = "jasper_report_actual_file_name",nullable = false)
	private String jasperReportActualFileName;

	@Column(name = "framework_type", nullable = false)
	private String frameworkType;

	@Transient
	Boolean mapped;
	@Transient
	Long panelReportMappingId;

}

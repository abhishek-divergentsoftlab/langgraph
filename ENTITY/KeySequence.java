package com.divergentsl.fibc.crm.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "key_sequence", schema = "common")
@Setter
@Getter
@NoArgsConstructor
public class KeySequence extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "key_sequence_id", nullable = false)
	private Long keySequenceId;

	@Column(name = "sequence_name", nullable = false)
	private String sequenceName;

	@Column(name = "current_sequence_no", nullable = false)
	private BigDecimal currentSequenceNo;

	@Column(name = "start_sequence_no", nullable = false)
	private BigDecimal startSequenceNo;

	@Column(name = "increment", nullable = false)
	private BigDecimal increment;

	@Column(name = "prefix", nullable = false)
	private String prefix;

	@Column(name = "organization_id", nullable = false)
	private Long organizationId;
}
